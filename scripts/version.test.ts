import { describe, expect, it } from "bun:test";
import { execSync } from "node:child_process";
import { mkdtempSync, rmSync, writeFileSync } from "node:fs";
import { tmpdir } from "node:os";
import { join } from "node:path";
import {
  computeLandingPatch,
  computePatch,
  computeVersion,
  firstParentCount,
  isCommitOnMainChain,
  isValidVersion,
  parseMajorMinor,
  parseVersionFile,
  readBaseline,
  resolveHeadVersion,
  resolveLandingVersion,
  resolveVersion,
} from "./version";

describe("version format", () => {
  it("accepts only MAJOR.MINOR.PATCH", () => {
    expect(isValidVersion("0.0.1")).toBe(true);
    expect(isValidVersion("1.2.62")).toBe(true);
    expect(isValidVersion("0.0")).toBe(false);
    expect(isValidVersion("1.0")).toBe(false);
    expect(isValidVersion("v0.0.1")).toBe(false);
    expect(isValidVersion("0.0.1-foo")).toBe(false);
  });

  it("extracts MAJOR.MINOR for the checked-in line", () => {
    expect(parseMajorMinor("0.0.0")).toBe("0.0");
    expect(parseMajorMinor("1.2.62")).toBe("1.2");
  });

  it("rejects a version without PATCH", () => {
    expect(() => parseMajorMinor("1.0")).toThrow();
  });
});

describe("version calculation", () => {
  it("gives the root commit the starting PATCH", () => {
    // count(root) == count(B), so PATCH == starting PATCH.
    expect(computePatch(1, 1, 1)).toBe(1);
    expect(computeVersion("0.0", 1, 1, 1)).toBe("0.0.1");
  });

  it("climbs one PATCH per first-parent commit on main", () => {
    expect(computePatch(1, 2, 1)).toBe(2);
    expect(computeVersion("0.0", 1, 2, 1)).toBe("0.0.2");
    expect(computeVersion("0.0", 1, 100, 1)).toBe("0.0.100");
  });

  it("landing version is merge-base count plus one", () => {
    // Side-branch commits do not count until they land: even a branch
    // with several commits only advances PATCH by one on arrival.
    expect(computeLandingPatch(1, 1, 1)).toBe(2);
    expect(computeLandingPatch(1, 2, 1)).toBe(3);
  });

  it("respects a non-1 starting PATCH after a deliberate bump", () => {
    // New baseline at count 14 with starting PATCH 0: that commit is 1.0.0.
    expect(computeVersion("1.0", 0, 14, 14)).toBe("1.0.0");
    expect(computeVersion("1.0", 0, 15, 14)).toBe("1.0.1");
  });
});

describe("VERSION file", () => {
  it("parses KEY=VALUE lines, ignoring comments and blanks", () => {
    const fields = parseVersionFile("# comment\n\nMAJOR_MINOR=0.0\nBASELINE_COMMIT=abc\nSTARTING_PATCH=1\n");
    expect(fields).toEqual({ MAJOR_MINOR: "0.0", BASELINE_COMMIT: "abc", STARTING_PATCH: "1" });
  });

  it("reads the checked-in baseline", () => {
    const info = readBaseline();
    expect(info.majorMinor).toBe("0.0");
    expect(info.startingPatch).toBe(1);
    expect(info.baselineCommit).toMatch(/^[0-9a-f]{40}$/);
  });

  it("gives the root commit MAJOR.MINOR.1", () => {
    const info = readBaseline();
    expect(firstParentCount(info.baselineCommit)).toBe(1);
    expect(resolveHeadVersion({ commit: info.baselineCommit })).toBe("0.0.1");
  });

  it("gives HEAD its first-parent version on main", () => {
    const info = readBaseline();
    const countB = firstParentCount(info.baselineCommit);
    const countHead = firstParentCount("HEAD");
    const head = resolveHeadVersion();
    const landing = resolveLandingVersion();
    expect(isValidVersion(head)).toBe(true);
    expect(isValidVersion(landing)).toBe(true);
    expect(head).toBe(computeVersion(info.majorMinor, info.startingPatch, countHead, countB));
    expect(head.startsWith("0.0.")).toBe(true);
    expect(landing.startsWith("0.0.")).toBe(true);
  });

  it("resolves the app version through the same path the build uses", () => {
    const version = resolveVersion();
    expect(isValidVersion(version)).toBe(true);
    expect(version.startsWith("0.0.")).toBe(true);
  });
});

function git(cwd: string, args: string): string {
  return execSync(`git ${args}`, { encoding: "utf8", cwd, stdio: ["ignore", "pipe", "pipe"] }).trim();
}

function commit(cwd: string, name: string, msg: string): void {
  writeFileSync(join(cwd, name), msg);
  git(cwd, "add .");
  git(cwd, `commit -m "${msg}"`);
}

// Main holds root + VERSION (count 2). Baseline is the root, so the main
// tip is 0.0.2 and any side branch lands as 0.0.3.
function setupVersionedRepo(dir: string): void {
  git(dir, "init -b main");
  git(dir, "config user.email test@example.com");
  git(dir, "config user.name Test");
  commit(dir, "a.txt", "root");
  const root = git(dir, "rev-parse HEAD");
  writeFileSync(
    join(dir, "VERSION"),
    `# test baseline\nMAJOR_MINOR=0.0\nBASELINE_COMMIT=${root}\nSTARTING_PATCH=1\n`,
  );
  git(dir, "add VERSION");
  git(dir, 'commit -m "version baseline"');
}

describe("detached HEAD version", () => {
  it("uses HEAD's version for a detached checkout at the tip of main", () => {
    const dir = mkdtempSync(join(tmpdir(), "aoc-version-"));
    try {
      setupVersionedRepo(dir);
      const tip = git(dir, "rev-parse HEAD");
      git(dir, `checkout --detach ${tip}`);
      expect(isCommitOnMainChain({ cwd: dir, mainRef: "main" })).toBe(true);
      // Count is 2, so PATCH is 2 (not the landing +1 = 3).
      expect(resolveVersion({ cwd: dir, mainRef: "main" })).toBe("0.0.2");
      expect(resolveVersion({ cwd: dir, mainRef: "main" })).toBe(resolveHeadVersion({ cwd: dir, mainRef: "main" }));
    } finally {
      rmSync(dir, { recursive: true, force: true });
    }
  });

  it("uses the landing version for a detached PR merge ref", () => {
    const dir = mkdtempSync(join(tmpdir(), "aoc-version-"));
    try {
      setupVersionedRepo(dir);
      git(dir, "checkout -b feature");
      commit(dir, "b.txt", "feature");
      const featureTip = git(dir, "rev-parse HEAD");
      // Keep main behind and detach at the would-be merge commit.
      git(dir, "checkout --detach main");
      git(dir, `merge --no-ff ${featureTip} -m merge`);
      // The merge commit is not on main's first-parent chain.
      expect(isCommitOnMainChain({ cwd: dir, mainRef: "main" })).toBe(false);
      // Merge-base is the main tip (count 2), so landing is 0.0.3.
      expect(resolveVersion({ cwd: dir, mainRef: "main" })).toBe("0.0.3");
      expect(resolveVersion({ cwd: dir, mainRef: "main" })).toBe(resolveLandingVersion({ cwd: dir, mainRef: "main" }));
    } finally {
      rmSync(dir, { recursive: true, force: true });
    }
  });

  it("uses the landing version for a detached side-branch commit", () => {
    const dir = mkdtempSync(join(tmpdir(), "aoc-version-"));
    try {
      setupVersionedRepo(dir);
      git(dir, "checkout -b feature");
      commit(dir, "b.txt", "feature1");
      commit(dir, "c.txt", "feature2");
      const featureTip = git(dir, "rev-parse HEAD");
      git(dir, `checkout --detach ${featureTip}`);
      expect(isCommitOnMainChain({ cwd: dir, mainRef: "main" })).toBe(false);
      // Two side commits still land as a single +1 from the main tip.
      expect(resolveVersion({ cwd: dir, mainRef: "main" })).toBe("0.0.3");
      expect(resolveVersion({ cwd: dir, mainRef: "main" })).toBe(resolveLandingVersion({ cwd: dir, mainRef: "main" }));
    } finally {
      rmSync(dir, { recursive: true, force: true });
    }
  });
});

describe("first-parent counts in a scratch repo", () => {
  it("ignores side-branch commits until the merge lands", () => {
    const dir = mkdtempSync(join(tmpdir(), "aoc-version-"));
    try {
      git(dir, "init -b main");
      git(dir, "config user.email test@example.com");
      git(dir, "config user.name Test");
      commit(dir, "a.txt", "root");
      const root = git(dir, "rev-parse HEAD");
      expect(firstParentCount(root, dir)).toBe(1);

      // Side branch with two commits.
      git(dir, "checkout -b feature");
      commit(dir, "b.txt", "feature1");
      commit(dir, "c.txt", "feature2");
      const featureTip = git(dir, "rev-parse HEAD");
      expect(firstParentCount(featureTip, dir)).toBe(3);

      git(dir, "checkout main");
      commit(dir, "d.txt", "main1");
      expect(firstParentCount("HEAD", dir)).toBe(2);

      // Merge the feature branch: main's first-parent chain is
      // root -> main1 -> merge, so the count is 3, not 5.
      git(dir, "merge --no-ff feature -m merge");
      const mergeHead = git(dir, "rev-parse HEAD");
      const countAfterMerge = firstParentCount(mergeHead, dir);
      expect(countAfterMerge).toBe(3);
      // Neither feature commit adds a separate PATCH on main.
      expect(computeVersion("0.0", 1, countAfterMerge, 1)).toBe("0.0.3");
    } finally {
      rmSync(dir, { recursive: true, force: true });
    }
  });
});
