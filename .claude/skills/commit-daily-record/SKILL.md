---
name: commit-daily-record
description: Commit and push today's study record in this repository with the message "day <N>", where N is the day number of today's row in the weekly record table. Use when the user asks to commit, save, or push today's record.
---

# Commit Daily Record

Stage only the weekly record file that contains today's row, commit it as
`day <N>`, and push.

## Find today's day number

1. Get today's date in the user's timezone (Asia/Taipei, UTC+08:00) as
   `YYYY-MM-DD`. Don't use the machine's UTC date.
2. Search the weekly record files (`week */week* record.md`) for the table row
   whose Date column equals today's date, for example:

   ```text
   | Day122 | 2026-12-02 | [1049. Last Stone Weight II](...) | ... |
   ```

3. Take `N` from the Day column of that row (`Day122` → `122`). That file is
   the record file to commit.

If no row matches today's date, or more than one file matches, stop and ask the
user which day number and file to use. Don't guess from the commit history.

## Commit and push

Run from the repository root, quoting the path because the folder names contain
spaces:

```bash
git add "week 18 0-1 knapsack and complete-knapsack foundations/week18 record.md"
git commit -m "day 122"
git push
```

- Add **only** the record file. Don't use `git add .` or `git add -A`, and don't
  stage other changed files unless the user asks for them.
- The message is exactly `day <N>`: lowercase `day`, one space, the number.
- If `git commit` says there is nothing to commit, tell the user the record has
  no new changes and don't push.
- If `git push` is rejected (for example, the remote has new commits), report the
  error. Suggest `git pull` and let the user decide. Never use `--force`.

## Report

Tell the user the file that was committed, the commit message, and whether the
push succeeded.
