#!/usr/bin/env python3
"""Report-only heuristics for compressed Java formatting. Never rewrites or fails CI."""
from __future__ import annotations
import argparse
import json
import re
from pathlib import Path

SKIP = {".git", ".gradle", ".idea", "build", "out", "target", "node_modules"}

def inspect(path: Path, root: Path) -> dict:
    text = path.read_text(encoding="utf-8", errors="replace")
    lines = text.splitlines()
    findings = []
    for number, line in enumerate(lines, 1):
        code = line.split("//", 1)[0]
        if len(line) > 160:
            findings.append({"line": number, "kind": "very-long-line", "detail": str(len(line)) + " characters"})
        elif len(line) > 120:
            findings.append({"line": number, "kind": "long-line", "detail": str(len(line)) + " characters"})
        if "\t" in line:
            findings.append({"line": number, "kind": "tab-indentation", "detail": "tab found"})
        if line.rstrip(" \t") != line:
            findings.append({"line": number, "kind": "trailing-whitespace", "detail": "trailing spaces or tabs"})
        if re.search(r"\b(if|while)\s*\(.*\)\s*(?!\{)\S.*;", code):
            findings.append({"line": number, "kind": "inline-control-statement", "detail": "control flow and statement share a line"})
        if re.search(r"\b(if|while|for)\s*\(.*\)\s*\{[^{}]*\}", code):
            findings.append({"line": number, "kind": "one-line-control-block", "detail": "control-flow block is on one line"})
        without_for = re.sub(r"\bfor\s*\([^)]*\)", "", code)
        if without_for.count(";") > 1:
            findings.append({"line": number, "kind": "multiple-statements", "detail": "multiple statement terminators on one line"})
        if re.search(r"\)\s*\{\s*\S", code):
            findings.append({"line": number, "kind": "inline-method-body", "detail": "declaration and body share a line"})
    if text and not text.endswith("\n"):
        findings.append({"line": max(1, len(lines)), "kind": "missing-final-newline", "detail": "missing final newline"})
    return {"path": path.relative_to(root).as_posix(), "line_count": len(lines), "findings": findings}

def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--root", type=Path, default=Path("."))
    parser.add_argument("--markdown", type=Path)
    parser.add_argument("--json", type=Path)
    args = parser.parse_args()
    root = args.root.resolve()
    paths = sorted(p for p in root.rglob("*.java") if not any(part in SKIP for part in p.parts))
    reports = [inspect(path, root) for path in paths]
    counts = {}
    for item in reports:
        for finding in item["findings"]:
            kind = finding["kind"]
            counts[kind] = counts.get(kind, 0) + 1
    report = {
        "files_scanned": len(reports),
        "files_with_findings": sum(bool(x["findings"]) for x in reports),
        "finding_counts": dict(sorted(counts.items())),
        "files": [x for x in reports if x["findings"]],
    }
    lines = [
        "# Java readability scan (advisory)",
        "",
        "- Java source files scanned: **" + str(report["files_scanned"]) + "**",
        "- Files with heuristic findings: **" + str(report["files_with_findings"]) + "**",
        "",
        "This is a review aid, not a style verdict. It does not rewrite code or fail CI. Inspect each finding in context.",
        "",
        "## Findings by category",
        "",
    ]
    lines.extend("- " + k + ": " + str(v) for k, v in report["finding_counts"].items())
    lines.extend(["", "## Files", ""])
    for item in report["files"]:
        lines.append(item["path"] + " (" + str(item["line_count"]) + " lines)")
        for finding in item["findings"]:
            lines.append("- L" + str(finding["line"]) + ": " + finding["kind"] + " — " + finding["detail"])
        lines.append("")
    summary = "\n".join(lines)
    print(summary)
    if args.markdown:
        with args.markdown.open("a", encoding="utf-8") as output:
            output.write(summary + "\n")
    if args.json:
        args.json.write_text(json.dumps(report, indent=2) + "\n", encoding="utf-8")

if __name__ == "__main__":
    main()
