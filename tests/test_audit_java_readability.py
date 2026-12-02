import sys
import tempfile
import unittest
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

from scripts.audit_java_readability import inspect, remove_for_headers


class JavaReadabilityScannerTests(unittest.TestCase):
    def findings(self, source: str) -> list[dict]:
        with tempfile.TemporaryDirectory() as directory:
            root = Path(directory)
            sample = root / "Sample.java"
            sample.write_text(source, encoding="utf-8")
            return inspect(sample, root)["findings"]

    def test_multiline_text_block_does_not_open_comment_state(self) -> None:
        findings = self.findings(
            'class Sample {\n'
            '    String text = """\n'
            '        if (fake) return; /* text, not a comment\n'
            '        """;\n'
            '    if (real) return;\n'
            '}\n'
        )
        inline_lines = [
            item["line"] for item in findings
            if item["kind"] == "inline-control-statement"
        ]
        self.assertEqual(inline_lines, [5])

    def test_escaped_triple_quote_can_overlap_closing_delimiter(self) -> None:
        findings = self.findings(
            'class Sample {\n'
            '    String text = """\n'
            '        escaped: \\""""\n'
            '    if (real) return;\n'
            '}\n'
        )
        inline_lines = [
            item["line"] for item in findings
            if item["kind"] == "inline-control-statement"
        ]
        self.assertEqual(inline_lines, [4])

    def test_genuine_do_while_trailer_is_not_flagged(self) -> None:
        findings = self.findings(
            'class Sample {\n'
            '    void run() {\n'
            '        do {\n'
            '            work();\n'
            '        } while (ready);\n'
            '    }\n'
            '}\n'
        )
        self.assertFalse(any(
            item["kind"] == "inline-control-statement" for item in findings
        ))

    def test_standalone_block_followed_by_while_is_flagged(self) -> None:
        findings = self.findings(
            'class Sample {\n'
            '    void run() {\n'
            '        {} while (ready) work();\n'
            '    }\n'
            '}\n'
        )
        inline_lines = [
            item["line"] for item in findings
            if item["kind"] == "inline-control-statement"
        ]
        self.assertEqual(inline_lines, [3])

    def test_nested_block_inside_do_does_not_consume_do_marker(self) -> None:
        findings = self.findings(
            'class Sample {\n'
            '    void run() {\n'
            '        do {\n'
            '            {} while (ready) work();\n'
            '        } while (done);\n'
            '    }\n'
            '}\n'
        )
        inline_lines = [
            item["line"] for item in findings
            if item["kind"] == "inline-control-statement"
        ]
        self.assertEqual(inline_lines, [4])

    def test_nested_do_while_trailers_are_not_flagged(self) -> None:
        findings = self.findings(
            'class Sample {\n'
            '    void run() {\n'
            '        do {\n'
            '            do { work(); } while (inner);\n'
            '        } while (outer);\n'
            '    }\n'
            '}\n'
        )
        self.assertFalse(any(
            item["kind"] == "inline-control-statement" for item in findings
        ))

    def test_for_header_semicolons_are_not_multiple_statements(self) -> None:
        code = "for (int i = 0; i < 10; i++) { work(); }"
        self.assertEqual(remove_for_headers(code).count(";"), 1)
        findings = self.findings(
            'class Sample {\n'
            '    void run() {\n'
            '        for (int i = 0; i < 10; i++) { work(); }\n'
            '    }\n'
            '}\n'
        )
        self.assertFalse(any(
            item["kind"] == "multiple-statements" for item in findings
        ))

    def test_semicolons_inside_strings_and_comments_are_ignored(self) -> None:
        findings = self.findings(
            'class Sample {\n'
            '    String message = "first; second;";\n'
            '    /* first; second; */\n'
            '}\n'
        )
        self.assertFalse(any(
            item["kind"] == "multiple-statements" for item in findings
        ))

    def test_missing_final_newline_is_reported(self) -> None:
        findings = self.findings("class Sample {}")
        self.assertTrue(any(
            item["kind"] == "missing-final-newline" for item in findings
        ))


if __name__ == "__main__":
    unittest.main()
