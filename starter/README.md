# Drop-in Starter Kit

Copy-paste starter for a fresh IntelliJ IDEA project with no git clone and no external dependencies (plain JDK 17+). Neither file has a `package` declaration, so you can drop them straight into your source roots.

## Files

- `Day01.java` — standalone solver with a built-in example self-check (`PASS` / `FAIL`) and file input reader. Needs only JDK 17+.
- `Day01Test.java` — optional JUnit 5 test file if JUnit is available in your project.

## Paste into a new IntelliJ project

1. Create a new Java project (**File → New → Project → Java**, JDK 17+, IntelliJ build system — no Maven or Gradle required).
2. Copy `Day01.java` into `src/Day01.java`.
3. Optional (only if you have JUnit 5): copy `Day01Test.java` into `src/test/java/Day01Test.java` (or a folder marked as Test Sources Root, such as `test/Day01Test.java`).

## Put your puzzle input

1. Create an `input/` folder in the project root (IntelliJ's default working directory).
2. Save your puzzle input as `input/day01.txt`.

Never commit puzzle inputs or puzzle text to a public repository.

## Run

1. Paste the example from the puzzle page into `EXAMPLE` in `Day01.java` and set `EXPECTED_PART1` (leave `EXPECTED_PART2` as `null` until Part 2 unlocks).
2. Run `main`:
   - **IntelliJ**: click the green play icon next to `main`.
   - **Terminal (single-file mode, JDK 17+)**:
     ```bash
     java src/Day01.java
     ```
     You can also pass an explicit input path: `java src/Day01.java path/to/day01.txt`.
3. `main` runs the example self-check first and prints `PASS` or `FAIL`. Once all enabled checks pass, it reads `input/day01.txt` and prints Part 1 and Part 2.

`part1` and `part2` return `long` by default. If a puzzle's answer is text, change their return types and `EXPECTED_PART1` / `EXPECTED_PART2` to `String`.

## Rename for Day N (Days 1–12)

1. Copy `Day01.java` to `DayNN.java` (for example, `Day05.java`).
2. Rename the class to `DayNN` and change `DAY = 1` to `DAY = 5` (this automatically points `INPUT_PATH` to `input/day05.txt`).
3. Save that day's input to `input/day05.txt`.
4. If using the optional JUnit file, copy `Day01Test.java` to `DayNNTest.java` and replace `Day01` with `DayNN`.
