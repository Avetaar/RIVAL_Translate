# © Rival — Avetaar | Developer: Avetaar | Telegram: @Avetaar | Team-Rights: Rival
# Official Channel: https://t.me/RivalStudio
from __future__ import annotations

import subprocess
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
REQUIRED = ("Team-Rights: Rival", "Avetaar", "https://t.me/RivalStudio")
SUFFIXES = {".kt", ".kts", ".xml", ".yml", ".md", ".toml", ".properties", ".py"}
SKIPPED = {"VERSION", "gradlew", "gradlew.bat", "verify_rights.py"}


def tracked_files() -> list[Path]:
    try:
        out = subprocess.check_output(["git", "ls-files"], cwd=ROOT, text=True)
        return [ROOT / line for line in out.splitlines() if line.strip()]
    except Exception:
        return [p for p in ROOT.rglob("*") if p.is_file()]


def main() -> None:
    missing: list[str] = []
    for path in tracked_files():
        if not path.exists() or path.name in SKIPPED or path.suffix not in SUFFIXES:
            continue
        text = path.read_text(encoding="utf-8", errors="ignore")
        if not all(token in text for token in REQUIRED):
            missing.append(str(path.relative_to(ROOT)))
    if missing:
        print("RIVAL rights header missing in:")
        for item in missing:
            print(" -", item)
        raise SystemExit(1)
    print("RIVAL rights headers verified")


if __name__ == "__main__":
    main()
