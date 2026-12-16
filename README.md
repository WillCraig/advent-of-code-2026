# Advent of Code 2026

Java 21. This year is **12 days** (December 1–12), two parts each.

Puzzles live at [adventofcode.com/2026](https://adventofcode.com/2026). This is a
**public** repo: don't commit puzzle text, your personal inputs, or your session
cookie. Ever. (`.gitignore` blocks real inputs and cookie files — keep it that way.)

## The main workflow: copy-paste one standalone file

The work computer can't clone repos, install a CLI, or hold your AoC session
cookie. So the primary layout is **`standalone/` — one self-contained file per
day**. No package, no Gradle, no external dependencies. Will's `Input` helpers
(`read(Path)`, `lines`, `ints`, `grid`) are inlined in every file, in the same
style as Day 1.

| Day | File | Status |
|-----|------|--------|
| 1 | [Day01Standalone.java](standalone/Day01Standalone.java) | Sample + step comments in place |
| 2 | [Day02Standalone.java](standalone/Day02Standalone.java) | Stub — add the sample when you start it |
| 3 | [Day03Standalone.java](standalone/Day03Standalone.java) | Stub — add the sample when you start it |
| 4 | [Day04Standalone.java](standalone/Day04Standalone.java) | Stub — add the sample when you start it |
| 5 | [Day05Standalone.java](standalone/Day05Standalone.java) | Stub — add the sample when you start it |
| 6 | [Day06Standalone.java](standalone/Day06Standalone.java) | Stub — add the sample when you start it |
| 7 | [Day07Standalone.java](standalone/Day07Standalone.java) | Stub — add the sample when you start it |
| 8 | [Day08Standalone.java](standalone/Day08Standalone.java) | Stub — add the sample when you start it |
| 9 | [Day09Standalone.java](standalone/Day09Standalone.java) | Stub — add the sample when you start it |
| 10 | [Day10Standalone.java](standalone/Day10Standalone.java) | Stub — add the sample when you start it |
| 11 | [Day11Standalone.java](standalone/Day11Standalone.java) | Stub — add the sample when you start it |
| 12 | [Day12Standalone.java](standalone/Day12Standalone.java) | Stub — add the sample when you start it |

**Learning mode is sacred:** `part1` / `part2` in these files are unsolved stubs
returning `0`. Nothing here solves a puzzle for you — you write the syntax
yourself. Day 1 already has its worked-out step comments; the other days get a
sample when you start each one.

### At work (copy-paste in, run, film it)

1. Open the day's raw file on GitHub — e.g.
   `https://raw.githubusercontent.com/WillCraig/advent-of-code-2026/main/standalone/Day01Standalone.java`
   (or open the file in the repo and click **Raw**).
2. Select all → copy → paste into a new `DayNNStandalone.java` at work.
3. Run the embedded sample (no args):
   ```bash
   java DayNNStandalone.java
   ```
4. Or run your real input (save it as a text file at work first):
   ```bash
   java DayNNStandalone.java dayNN.txt
   ```
   Replace `NN` with the day, e.g. `java Day01Standalone.java day01.txt`.
   With no args, Day 1 runs its real sample check; Days 2–12 run a clearly
   marked sample placeholder until you paste that day's sample in.

### Back home (film it, same file out)

When the file at work is finished, film the screen with the **wtrgt iPhone OCR
app**, send the recognised text to Muse, and Muse drops it back into the
**same** `standalone/DayNNStandalone.java` file here, runs/submits it from home,
and commits. One file in, same file out.

### New standalone day (home machine)

Days 1–12 already exist as stubs. If you ever need to regenerate one:

```bash
./scripts/make-standalone.sh N
```

It generates `standalone/DayNNStandalone.java` from
`templates/DayNNStandalone.java` and refuses to overwrite an existing file.

## Home setup: Java 21 + aoc-cli

The standalone files need only Java 21. For downloading real inputs and
submitting from a home machine, install `aoc` (upstream
[scarvalhojr/aoc-cli](https://github.com/scarvalhojr/aoc-cli)):

- **Arch / Omarchy (Delvargo):** with Rust/cargo available,
  `cargo install aoc-cli`. (Verified on Delvargo 2026-12-13: Java
  Temurin 21.0.13.1 via mise, aoc-cli 0.12.0. The cargo build of 0.12.0
  fails against this machine's OpenSSL 4, so the upstream
  `x86_64-unknown-linux-musl` release binary of the same version was
  installed to `~/.local/bin/aoc` instead — `aoc --version` → `aoc-cli 0.12.0`.)
- **macOS:** `brew install scarvalhojr/tap/aoc-cli`

**The one step only Will does:** create the session cookie file yourself —
put just your `session` cookie value (browser DevTools → Application →
Cookies → `session` on adventofcode.com) in `~/.adventofcode.session`,
then `chmod 600 ~/.adventofcode.session`, and verify with:

```bash
aoc calendar --year 2026
```

The cookie **never** goes on the work machine and **never** gets committed.
It lives only in that file, on home machines only.

If `AOC_SESSION` is unset, `./fetch` falls back to `~/.adventofcode.session` (the file `aoc-cli` uses).

The session cookie is in the browser under DevTools → Application → Cookies → `session` on adventofcode.com.

## Archive: the Gradle layout (home-only, not the work workflow)

`src/`, `build.gradle.kts`, and the old `./newday` / `./fetch` scripts are the
original Gradle layout. They are kept as an archive / home-only layout and are
**not** the work workflow — the `standalone/` files above are the single source
of truth. Don't develop new days in the Gradle layout unless you are
deliberately reviving it at home.

For reference only, the old layout was: `./newday 2` to scaffold a Gradle day,
`./gradlew test`, `./gradlew run -Pday=1`, and `./fetch 1` with
`AOC_SESSION=...` exported (never commit that). Personal inputs go in
`inputs/dayNN.txt`, which is gitignored.

## Archive: drop-in starter kit (copy-paste, no clone)

If you can't clone the repo (e.g. setting up a fresh IntelliJ project by hand), see [`starter/`](starter/README.md) for a zero-dependency single-file JDK 17+ starter. This is an earlier copy-paste alternative kept for reference — `standalone/` above is the primary workflow.

## Coding from iPad

Open the repo on [github.com/WillCraig/advent-of-code-2026](https://github.com/WillCraig/advent-of-code-2026), then **Code → Codespaces → Create codespace on main**. The 2-core machine is enough. Stop the codespace when you're done to save free hours.
