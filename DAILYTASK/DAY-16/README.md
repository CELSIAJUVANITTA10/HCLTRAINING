## Task 3: Risks of Rebasing Shared Branches

Rebasing a shared branch can cause problems because it rewrites Git commit history and changes commit hashes.

Other developers may still have the old commits in their local repositories. This can lead to:
- History mismatch
- Push and pull conflicts
- Duplicate commits
- Collaboration difficulties

**Best Practice:**
- Use `rebase` for private feature branches.
- Use `merge` for shared branches.
- Avoid rewriting commits that other developers are already using.