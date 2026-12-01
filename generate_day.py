#!/usr/bin/env python3
"""Generate an Advent of Code day from the DayTemplate Java templates.

Usage: python generate_day.py [day] [year]
Example: python generate_day.py 2 2026
"""

import argparse
from pathlib import Path


ROOT = Path(__file__).resolve().parent
TEMPLATE_PACKAGE = "org.likid.aoc.util"
MAIN_TEMPLATE = ROOT / "src" / "main" / "java" / "org" / "likid" / "aoc" / "util" / "DayTemplate.java"
TEST_TEMPLATE = ROOT / "src" / "test" / "java" / "org" / "likid" / "aoc" / "util" / "DayTemplateTest.java"


def render(template: str, day: int, year: int) -> str:
    package = f"org.likid.aoc.year{year}.day{day}"
    return (
        template.replace(f"package {TEMPLATE_PACKAGE};", f"package {package};", 1)
        .replace("import org.likid.aoc.util.DayTemplate;", f"import {package}.Day{day};")
        .replace("DayTemplateTest", f"Day{day}Test")
        .replace("DayTemplate", f"Day{day}")
    )


def create_if_missing(path: Path, content: str) -> None:
    if path.exists():
        print(f"Skipped (already exists): {path.relative_to(ROOT)}")
        return

    path.parent.mkdir(parents=True, exist_ok=True)
    try:
        with path.open("x", encoding="utf-8") as output:
            output.write(content)
    except FileExistsError:
        print(f"Skipped (already exists): {path.relative_to(ROOT)}")
        return

    print(f"Generated {path.relative_to(ROOT)}")


def prompt_for_integer(prompt: str, name: str, parser: argparse.ArgumentParser) -> int:
    try:
        return int(input(prompt))
    except ValueError:
        parser.error(f"{name} must be an integer")


def main() -> None:
    parser = argparse.ArgumentParser(description="Generate an AoC Java class and test.")
    parser.add_argument("day", type=int, nargs="?", help="Advent of Code day (1-25)")
    parser.add_argument("year", type=int, nargs="?", help="Advent of Code year (2015 or later)")
    args = parser.parse_args()

    day = args.day if args.day is not None else prompt_for_integer("Day (1-25): ", "day", parser)
    year = args.year if args.year is not None else prompt_for_integer("Year (2015 or later): ", "year", parser)

    if not 1 <= day <= 25:
        parser.error("day must be between 1 and 25")
    if year < 2015:
        parser.error("year must be 2015 or later")

    main_directory = (
        ROOT
        / "src"
        / "main"
        / "java"
        / "org"
        / "likid"
        / "aoc"
        / f"year{year}"
        / f"day{day}"
    )
    test_directory = (
        ROOT
        / "src"
        / "test"
        / "java"
        / "org"
        / "likid"
        / "aoc"
        / f"year{year}"
        / f"day{day}"
    )
    resources_directory = (
        ROOT
        / "src"
        / "test"
        / "resources"
        / f"year{year}"
        / f"day{day}"
    )
    main_file = main_directory / f"Day{day}.java"
    test_file = test_directory / f"Day{day}Test.java"
    example_file = resources_directory / "example"
    input_file = resources_directory / "input"

    if main_file.exists():
        print(f"Skipped (already exists): {main_file.relative_to(ROOT)}")
    else:
        main_content = render(MAIN_TEMPLATE.read_text(encoding="utf-8"), day, year)
        create_if_missing(main_file, main_content)

    if test_file.exists():
        print(f"Skipped (already exists): {test_file.relative_to(ROOT)}")
    else:
        test_content = render(TEST_TEMPLATE.read_text(encoding="utf-8"), day, year)
        create_if_missing(test_file, test_content)

    create_if_missing(example_file, "")
    create_if_missing(input_file, "")


if __name__ == "__main__":
    main()
