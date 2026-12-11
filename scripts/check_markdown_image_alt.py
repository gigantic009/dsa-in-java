#!/usr/bin/env python3
"""Fail CI when repository Markdown embeds images without descriptive alt text."""
from pathlib import Path
import re
import sys

ROOT = Path(__file__).resolve().parents[1]
IMAGE = re.compile(r"!\[([^\]]*)\]\(([^)]+)\)")
EXCLUDED = {".git", ".github", "node_modules", "target", "build"}


def main() -> int:
    failures = []
    for path in ROOT.rglob("*.md"):
        if any(part in EXCLUDED for part in path.parts):
            continue
        text = path.read_text(encoding="utf-8", errors="replace")
        for line_number, line in enumerate(text.splitlines(), 1):
            for match in IMAGE.finditer(line):
                alt, target = match.groups()
                if not alt.strip():
                    failures.append(f"{path.relative_to(ROOT)}:{line_number}: image missing descriptive alt text ({target})")
    if failures:
        print("\n".join(failures))
        print(f"Accessibility check failed: {len(failures)} image(s) need alt text.")
        return 1
    print("Accessibility check passed: all Markdown images have non-empty alt text.")
    return 0


if __name__ == "__main__":
    sys.exit(main())
