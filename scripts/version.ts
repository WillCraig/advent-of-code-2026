import { readFileSync } from "node:fs";
import { execSync } from "node:child_process";
import { join } from "node:path";

/**
 * Version calculation per the Versioning rule in AGENTS.md.
 *
 * PATCH(c) = starting PATCH + count(c) - count(B), where count(c) is the
 * first-parent commit count from the root through c, and B is the baseline
 * commit recorded in the VERSION file. MAJOR.MINOR and the baseline are
 * checked in; PATCH is calculated from git when a build runs, never
 * hand-bumped.
 *
 * "Am I on main?" is decided from history, never from the branch name:
 * HEAD counts as on main when it is on the first-parent chain of
 * origin/main. Otherwise it is a side branch (or PR merge ref) and the
 * version is the one it gets on landing: merge-base count plus 1.
 */

export interface VersionBaselineInfo {
  /** MAJOR.MINOR line recorded in the VERSION file, e.g. "0.0". */
  majorMinor: string;
  /** Baseline commit SHA where the MAJOR.MINOR line started. */
  baselineCommit: string;
  /** PATCH value of the baseline commit. */
  startingPatch: number;
}

export interface ResolveOptions {
  commit?: string;
  mainRef?: string;
  cwd?: string;
}

const VERSION_RE = /^\d+\.\d+\.\d+$/;

export function isValidVersion(version: string): boolean {
  return VERSION_RE.test(version);
}

export function parseMajorMinor(version: string): string {
  if (!isValidVersion(version)) {
    throw new Error(`Invalid version "${version}": expected MAJOR.MINOR.PATCH`);
  }
  const parts = version.split(".");
  return `${parts[0]}.${parts[1]}`;
}

export function computePatch(startingPatch: number, countC: number, countB: number): number {
  return startingPatch + countC - countB;
}

export function computeVersion(majorMinor: string, startingPatch: number, countC: number, countB: number): string {
  const patch = computePatch(startingPatch, countC, countB);
  return `${majorMinor}.${patch}`;
}

/** PATCH the side branch will have when it lands: merge-base count + 1. */
export function computeLandingPatch(startingPatch: number, countMergeBase: number, countB: number): number {
  return computePatch(startingPatch, countMergeBase + 1, countB);
}

function git(args: string, cwd?: string): string {
  return execSync(`git ${args}`, { encoding: "utf8", cwd, stdio: ["ignore", "pipe", "pipe"] }).trim();
}

export function firstParentCount(commit: string, cwd?: string): number {
  const out = git(`rev-list --first-parent --count ${commit}`, cwd);
  const n = Number(out);
  if (!Number.isInteger(n) || n < 0) {
    throw new Error(`Unexpected first-parent count for ${commit}: "${out}"`);
  }
  return n;
}

export function mergeBase(a: string, b: string, cwd?: string): string {
  return git(`merge-base ${a} ${b}`, cwd);
}

/**
 * True when the commit sits on the first-parent chain of the default
 * branch (`git rev-list --first-parent <mainRef>`), regardless of the
 * checked-out branch name. CI checkouts are detached, so the branch
 * name cannot decide this.
 */
export function isCommitOnMainChain(opts: ResolveOptions = {}): boolean {
  const commit = opts.commit ?? "HEAD";
  const mainRef = opts.mainRef ?? resolveMainRef(opts.cwd);
  let commitSha: string;
  try {
    commitSha = git(`rev-parse ${commit}`, opts.cwd);
  } catch {
    return false;
  }
  let chain: string;
  try {
    chain = git(`rev-list --first-parent ${mainRef}`, opts.cwd);
  } catch {
    return false;
  }
  return chain.split("\n").some((line) => line.trim() === commitSha);
}

/** Prefer origin/main, fall back to local main. */
export function resolveMainRef(cwd?: string): string {
  for (const ref of ["origin/main", "main"]) {
    try {
      git(`rev-parse --verify ${ref}`, cwd);
      return ref;
    } catch {
      continue;
    }
  }
  return "main";
}

/** Parse `KEY=VALUE` lines (`#` comments and blanks ignored). */
export function parseVersionFile(text: string): Record<string, string> {
  const out: Record<string, string> = {};
  for (const line of text.split("\n")) {
    const trimmed = line.trim();
    if (trimmed === "" || trimmed.startsWith("#")) continue;
    const eq = trimmed.indexOf("=");
    if (eq === -1) continue;
    out[trimmed.slice(0, eq).trim()] = trimmed.slice(eq + 1).trim();
  }
  return out;
}

export function readBaseline(cwd?: string): VersionBaselineInfo {
  const root = cwd ?? process.cwd();
  const raw = readFileSync(join(root, "VERSION"), "utf8");
  const fields = parseVersionFile(raw);
  const majorMinor = fields["MAJOR_MINOR"] ?? "";
  const baselineCommit = fields["BASELINE_COMMIT"] ?? "";
  const startingPatchRaw = fields["STARTING_PATCH"] ?? "";
  if (!/^\d+\.\d+$/.test(majorMinor)) {
    throw new Error(`VERSION MAJOR_MINOR must be MAJOR.MINOR, got "${majorMinor}"`);
  }
  if (!/^[0-9a-f]{40}$/.test(baselineCommit)) {
    throw new Error(`VERSION BASELINE_COMMIT must be a full commit SHA, got "${baselineCommit}"`);
  }
  const startingPatch = Number(startingPatchRaw);
  if (!Number.isInteger(startingPatch) || startingPatch < 0) {
    throw new Error(`VERSION STARTING_PATCH must be a non-negative integer, got "${startingPatchRaw}"`);
  }
  return { majorMinor, baselineCommit, startingPatch };
}

/** Version of the given commit itself (correct when on main). */
export function resolveHeadVersion(opts: ResolveOptions = {}): string {
  const info = readBaseline(opts.cwd);
  const countB = firstParentCount(info.baselineCommit, opts.cwd);
  const countC = firstParentCount(opts.commit ?? "HEAD", opts.cwd);
  return computeVersion(info.majorMinor, info.startingPatch, countC, countB);
}

/** Version the current HEAD will have once merged onto main. */
export function resolveLandingVersion(opts: ResolveOptions = {}): string {
  const info = readBaseline(opts.cwd);
  const countB = firstParentCount(info.baselineCommit, opts.cwd);
  const mainRef = opts.mainRef ?? resolveMainRef(opts.cwd);
  const base = mergeBase(opts.commit ?? "HEAD", mainRef, opts.cwd);
  const countBase = firstParentCount(base, opts.cwd);
  const patch = computeLandingPatch(info.startingPatch, countBase, countB);
  return `${info.majorMinor}.${patch}`;
}

/**
 * Version for the current checkout: HEAD's own version when HEAD is on
 * the default branch's first-parent chain, otherwise the landing
 * version (merge-base + 1) for a side branch or PR merge ref.
 * Branch names are not used: checkouts are detached in CI.
 */
export function resolveVersion(opts: ResolveOptions = {}): string {
  const mainRef = opts.mainRef ?? resolveMainRef(opts.cwd);
  const commit = opts.commit ?? "HEAD";
  if (commit !== "HEAD") {
    return resolveHeadVersion({ ...opts, mainRef, commit });
  }
  if (isCommitOnMainChain({ commit, mainRef, cwd: opts.cwd })) {
    return resolveHeadVersion({ ...opts, mainRef, commit });
  }
  return resolveLandingVersion({ ...opts, mainRef, commit });
}

export function checkIntentionalBump(input: {
  baseRef: string;
  labels: string[];
  body: string;
  cwd?: string;
}): { changed: boolean; declared: boolean } {
  const cwd = input.cwd;
  const root = cwd ?? process.cwd();
  let baseFields: Record<string, string>;
  try {
    baseFields = parseVersionFile(git(`show ${input.baseRef}:VERSION`, cwd));
  } catch {
    // No VERSION file at the base ref: establishing the first baseline
    // is setup, not a bump.
    return { changed: false, declared: true };
  }
  const headFields = parseVersionFile(readFileSync(join(root, "VERSION"), "utf8"));
  const changed =
    (baseFields["MAJOR_MINOR"] ?? "") !== (headFields["MAJOR_MINOR"] ?? "") ||
    (baseFields["BASELINE_COMMIT"] ?? "") !== (headFields["BASELINE_COMMIT"] ?? "") ||
    (baseFields["STARTING_PATCH"] ?? "") !== (headFields["STARTING_PATCH"] ?? "");
  if (!changed) return { changed: false, declared: true };
  const hasLabel = input.labels.some((label) => label.toLowerCase() === "version-bump");
  const bodyDeclares = /version-bump/i.test(input.body);
  return { changed: true, declared: hasLabel || bodyDeclares };
}

function main(): void {
  const args = process.argv.slice(2);
  const hasCheck = args.includes("--check");
  if (!hasCheck) {
    // Default: print the current version.
    console.log(resolveVersion());
    return;
  }
  const version = resolveVersion();
  if (!isValidVersion(version)) {
    console.error(`Computed version "${version}" is not MAJOR.MINOR.PATCH`);
    process.exit(1);
  }
  const info = readBaseline();
  if (!version.startsWith(`${info.majorMinor}.`)) {
    console.error(`Computed version "${version}" does not start with MAJOR.MINOR "${info.majorMinor}" from VERSION`);
    process.exit(1);
  }
  const eventName = process.env["GITHUB_EVENT_NAME"] ?? "";
  const baseRefFlag = args.find((a) => a.startsWith("--base-ref="));
  const baseRef = baseRefFlag ? baseRefFlag.slice("--base-ref=".length) : (process.env["BASE_REF"] ?? "origin/main");
  const isPR = eventName === "pull_request" || baseRefFlag !== undefined;
  if (isPR) {
    let labels: string[] = [];
    try {
      labels = JSON.parse(process.env["PR_LABELS"] ?? "[]") as string[];
    } catch {
      labels = [];
    }
    const body = process.env["PR_BODY"] ?? "";
    const result = checkIntentionalBump({ baseRef, labels, body });
    if (result.changed && !result.declared) {
      console.error(
        `MAJOR.MINOR or baseline changed vs ${baseRef} without a deliberate bump (add the "version-bump" label or mention version-bump in the PR body)`,
      );
      process.exit(1);
    }
  }
  console.log(version);
}

const invokedAsScript = process.argv[1] !== undefined && process.argv[1].endsWith("version.ts");
if (invokedAsScript) {
  main();
}
