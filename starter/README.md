# Drop-in Starter Kit

Single-file copy-paste starter for a fresh IntelliJ IDEA project with no git clone and no external dependencies (plain JDK 17+). There is no `package` line, so you can drop `Day01.java` straight into `src/`.

## Paste into a new IntelliJ project

1. Create a new Java project (**File → New → Project → Java**, JDK 17+, IntelliJ build system — no Maven or Gradle needed).
2. Copy `Day01.java` into `src/Day01.java`.

## Put your puzzle input

1. Create an `input/` folder in the project root (IntelliJ's default working directory).
2. Save your puzzle input as `input/day01.txt`.

Never commit personal puzzle inputs to a public repository.

## Run

- **IntelliJ**: click the green play icon next to `main`.
- **Terminal (single-file mode, JDK 17+)**:
  ```bash
  java src/Day01.java
  ```
  You can also pass an explicit input path: `java src/Day01.java path/to/day01.txt`.

`main` prints whether `part1(EXAMPLE)` matches `EXPECTED_PART1` (`true` / `false`), then reads `input/day01.txt` and prints Part 1 and Part 2. Once Part 2 unlocks, replace `EXPECTED_PART2 = -1L` with the Part 2 example answer to enable its check too.

`part1` and `part2` return `long` by default. If a puzzle's answer is text, change their return types and `EXPECTED_PART1` / `EXPECTED_PART2` to `String` (and compare with `.equals(...)`).

## Rename for Day N (Days 1–12)

1. Copy `Day01.java` to `DayNN.java` (for example, `Day05.java`).
2. Rename the class to `DayNN` and change `DAY = 1` to `DAY = 5` (this automatically points `INPUT_PATH` to `input/day05.txt`).
3. Replace `EXAMPLE`, `EXPECTED_PART1`, and reset `EXPECTED_PART2 = -1L`.
4. Save that day's input to `input/day05.txt`.
