# © Rival — Avetaar | Developer: Avetaar | Telegram: @Avetaar | Team-Rights: Rival
# Official Channel: https://t.me/RivalStudio
from __future__ import annotations

import argparse
import re
from datetime import date
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
VERSION_FILE = ROOT / "VERSION"
CHANGELOG = ROOT / "CHANGELOG.md"
SKIP_DIRS = {".git", "__pycache__", ".venv", "venv", "node_modules", "build", "dist"}


def read_version() -> tuple[int, int, int]:
    text = VERSION_FILE.read_text(encoding="utf-8").strip() if VERSION_FILE.exists() else "0.0.1"
    parts = tuple(int(p) for p in text.split("."))
    if len(parts) != 3:
        raise SystemExit("VERSION should be x.y.z")
    return parts  # type: ignore[return-value]


def bump(version: tuple[int, int, int], kind: str) -> tuple[int, int, int]:
    major, minor, patch = version
    if kind == "major":
        return major + 1, 0, 0
    if kind == "minor":
        return major, minor + 1, 0
    return major, minor, patch + 1


def main() -> None:
    parser = argparse.ArgumentParser()
    parser.add_argument("kind", choices=["patch", "minor", "major"], nargs="?", default="patch")
    parser.add_argument("--message", default="")
    args = parser.parse_args()

    current = read_version()
    new = bump(current, args.kind)
    new_text = ".".join(str(p) for p in new)
    old_text = ".".join(str(p) for p in current)

    VERSION_FILE.write_text(new_text + "\n", encoding="utf-8")

    for path in ROOT.rglob("*"):
        if not path.is_file() or path.suffix not in (".py", ".md") or path.name in {"VERSION", "CHANGELOG.md"}:
            continue
        if SKIP_DIRS & set(path.relative_to(ROOT).parts):
            continue
        try:
            text = path.read_text(encoding="utf-8")
        except (UnicodeDecodeError, OSError):
            continue
        updated = re.sub(r"\*\*الإصدار:\*\* \d+\.\d+\.\d+", f"**الإصدار:** {new_text}", text)
        if updated != text:
            path.write_text(updated, encoding="utf-8")

    detail = args.message or "تحديث"
    entry = f"## {new_text} — {date.today().isoformat()} — {args.kind}\n\n- {detail}\n"
    if CHANGELOG.exists():
        text = CHANGELOG.read_text(encoding="utf-8")
        CHANGELOG.write_text(text.replace("# سجل التغييرات\n", f"# سجل التغييرات\n\n{entry}", 1), encoding="utf-8")
    else:
        CHANGELOG.write_text(f"# سجل التغييرات\n\n{entry}", encoding="utf-8")

    print(f"version: {old_text} -> {new_text}")


if __name__ == "__main__":
    main()
