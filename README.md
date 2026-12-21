# Advent of Code 2026

Java 21, Gradle, and JUnit 5. This year is **12 days** (December 1–12), two parts each.

Puzzles live at [adventofcode.com/2026](https://adventofcode.com/2026). Don't commit puzzle text or your personal inputs.

## Open in IntelliJ

1. **File → Open** and choose this folder (`/Users/willy/Developer/advent-of-code-2026`).
2. Trust the project and use the Gradle wrapper when IntelliJ asks.
3. Open `Day01` and `Day01Test`, paste the sample from the puzzle page into the test, and start coding.

## Run tests and the day's main

- Tests: the green arrows in `Day01Test`, or `./gradlew test`
- Day 1's `main`: run it from the gutter in IntelliJ, or `./gradlew run -Pday=1`
- Put your personal input in `inputs/day01.txt` (that folder is gitignored)
- API docs for the helpers: hover any `Input` method in IntelliJ, or `./gradlew javadoc` and open `build/docs/javadoc/index.html`

`part1` and `part2` return `long`. Switch them to `String` if a later puzzle needs it.

## New day

```bash
./newday 2
```

## Fetch input (optional)

```bash
export AOC_SESSION=your_session_cookie   # never commit this
./fetch 1
```

If `AOC_SESSION` is unset, `./fetch` falls back to `~/.adventofcode.session` (the file `aoc-cli` uses).

The session cookie is in the browser under DevTools → Application → Cookies → `session` on adventofcode.com.

## Drop-in starter kit (copy-paste, no clone)

If you can't clone the repo (e.g. setting up a fresh IntelliJ project by hand), see [`starter/`](starter/README.md) for a zero-dependency single-file JDK 17+ starter.

## Coding from iPad

Open the repo on [github.com/WillCraig/advent-of-code-2026](https://github.com/WillCraig/advent-of-code-2026), then **Code → Codespaces → Create codespace on main**. The 2-core machine is enough. Stop the codespace when you're done to save free hours.
