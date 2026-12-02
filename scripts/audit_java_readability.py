#!/usr/bin/env python3
"""Report-only heuristics for compressed Java formatting. Never rewrites or fails CI."""
from __future__ import annotations
import argparse
import json
import re
from pathlib import Path

SKIP = {".git", ".gradle", ".idea", "build", "out", "target", "node_modules"}


def find_text_block_end(line: str, start: int) -> int | None:
    """Find an unescaped Java text-block closing delimiter on this line."""
    index = line.find('"""', start)
    while index >= 0:
        backslashes = 0
        cursor = index - 1
        while cursor >= 0 and line[cursor] == "\\":
            backslashes += 1
            cursor -= 1
        if backslashes % 2 == 0:
            return index
        index = line.find('"""', index + 1)
    return None


def code_only(line: str, in_block: bool, in_text_block: bool) -> tuple[str, bool, bool]:
    """Blank comments, strings and Java text blocks before counting code punctuation."""
    result: list[str] = []
    i = 0
    quote: str | None = None
    while i < len(line):
        if in_text_block:
            end = find_text_block_end(line, i)
            if end is None:
                return "".join(result), in_block, True
            i = end + 3
            in_text_block = False
            result.append(" ")
            continue

        if in_block:
            end = line.find("*/", i)
            if end < 0:
                return "".join(result), True, False
            i = end + 2
            in_block = False
            result.append(" ")
            continue

        if line.startswith('"""', i):
            in_text_block = True
            i += 3
            result.append(" ")
            continue

        char = line[i]
        if quote is not None:
            if char == "\\":
                i += 2
                continue
            if char == quote:
                quote = None
            i += 1
            continue

        if line.startswith("//", i):
            break
        if line.startswith("/*", i):
            in_block = True
            i += 2
            result.append(" ")
            continue
        if char in {"'", '"'}:
            quote = char
            result.append(" ")
            i += 1
            continue

        result.append(char)
        i += 1
    return "".join(result), in_block, in_text_block


def remove_for_headers(code: str) -> str:
    """Remove for-loop headers with balanced parentheses before counting semicolons."""
    result: list[str] = []
    i = 0
    while i < len(code):
        match = re.match(r"for\s*\(", code[i:])
        if match and (i == 0 or not (code[i - 1].isalnum() or code[i - 1] == "_")):
            open_index = i + match.end() - 1
            depth = 0
            j = open_index
            while j < len(code):
                if code[j] == "(":
                    depth += 1
                elif code[j] == ")":
                    depth -= 1
                    if depth == 0:
                        j += 1
                        break
                j += 1
            if depth == 0:
                result.append(" ")
                i = j
                continue
        result.append(code[i])
        i += 1
    return "".join(result)


def matching_close(code: str, open_index: int) -> int | None:
    depth = 0
    for index in range(open_index, len(code)):
        if code[index] == "(":
            depth += 1
        elif code[index] == ")":
            depth -= 1
            if depth == 0:
                return index
    return None


def inspect(path: Path, root: Path) -> dict:
    text = path.read_text(encoding="utf-8", errors="replace")
    lines = text.splitlines()
    findings: list[dict] = []
    in_block = False
    in_text_block = False
    brace_depth = 0
    do_block_depths: list[int] = []
    pending_do_keyword = False
    closed_do_previous_line = False

    for number, line in enumerate(lines, 1):
        code, in_block, in_text_block = code_only(line, in_block, in_text_block)
        if pending_do_keyword and code.strip() and not code.lstrip().startswith("{"):
            pending_do_keyword = False

        do_close_positions: list[int] = []
        for index, char in enumerate(code):
            if char == "{":
                brace_depth += 1
                prefix = code[:index].rstrip()
                opens_do_block = re.search(r"\bdo\s*$", prefix) is not None
                if pending_do_keyword and not prefix:
                    opens_do_block = True
                if opens_do_block:
                    do_block_depths.append(brace_depth)
                    pending_do_keyword = False
            elif char == "}":
                if do_block_depths and brace_depth == do_block_depths[-1]:
                    do_close_positions.append(index)
                    do_block_depths.pop()
                brace_depth -= 1

        if re.fullmatch(r"\s*do\s*", code):
            pending_do_keyword = True

        if len(line) > 160:
            findings.append({"line": number, "kind": "very-long-line", "detail": str(len(line)) + " characters"})
        elif len(line) > 120:
            findings.append({"line": number, "kind": "long-line", "detail": str(len(line)) + " characters"})
        if "\t" in line:
            findings.append({"line": number, "kind": "tab-indentation", "detail": "tab found"})
        if line.rstrip(" \t") != line:
            findings.append({"line": number, "kind": "trailing-whitespace", "detail": "trailing spaces or tabs"})

        control_match = re.search(r"\b(if|while|for)\s*\(", code)
        is_do_while = False
        if control_match and control_match.group(1) == "while":
            prefix = code[:control_match.start()].rstrip()
            close_index = len(prefix) - 1 if prefix.endswith("}") else -1
            same_line_do = re.search(r"\bdo\b.*;\s*while\s*\(", code) is not None
            if (close_index in do_close_positions
                    or (closed_do_previous_line and not prefix)
                    or same_line_do):
                is_do_while = True

        if control_match and not is_do_while:
            open_index = code.find("(", control_match.start())
            close_index = matching_close(code, open_index)
            if close_index is not None:
                remainder = code[close_index + 1:].strip()
                if remainder.startswith("{") and "}" in remainder:
                    findings.append({"line": number, "kind": "one-line-control-block", "detail": "control-flow block is on one line"})
                elif remainder and not remainder.startswith("{"):
                    findings.append({"line": number, "kind": "inline-control-statement", "detail": "control flow and statement share a line"})
        elif not control_match and re.search(r"\belse\s+(?!\{)\S", code):
            findings.append({"line": number, "kind": "inline-control-statement", "detail": "else and its statement share a line"})

        if remove_for_headers(code).count(";") > 1:
            findings.append({"line": number, "kind": "multiple-statements", "detail": "multiple statement terminators on one line"})
        if re.search(r"\)\s*\{\s*\S", code):
            findings.append({"line": number, "kind": "inline-method-body", "detail": "declaration and body share a line"})

        last_code_index = len(code.rstrip()) - 1
        closed_do_previous_line = (
            last_code_index >= 0 and last_code_index in do_close_positions
        )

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
    counts: dict[str, int] = {}
    for item in reports:
        for finding in item["findings"]:
            kind = finding["kind"]
            counts[kind] = counts.get(kind, 0) + 1

    report = {
        "files_scanned": len(reports),
        "files_with_findings": sum(bool(item["findings"]) for item in reports),
        "finding_counts": dict(sorted(counts.items())),
        "files": [item for item in reports if item["findings"]],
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
    lines.extend("- " + kind + ": " + str(count) for kind, count in report["finding_counts"].items())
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
