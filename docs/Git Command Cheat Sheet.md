# Git Command Cheat Sheet

This Git Command Cheat Sheet was made by Claude so expect errors, if you get stuck or have trouble working on with the git commands, feel free to reach out to other collaborators including me and maybe a quick search from the internet could also help.

## Contents

1. [Check Where You Are](#1-check-where-you-are)
2. [Everyday: Save and Upload](#2-everyday-save-and-upload)
3. [Download a Project](#3-download-a-project)
4. [Upload a Brand-New Project](#4-upload-a-brand-new-project)
5. [Connect a Folder to a Repo That Already Exists](#5-connect-a-folder-to-a-repo-that-already-exists)
6. [Change or Fix the Connection](#6-change-or-fix-the-connection)
7. [Ignore Files (.gitignore)](#7-ignore-files-gitignore)
8. [Remove From GitHub, Keep on Your Computer](#8-remove-from-github-keep-on-your-computer)
9. [Undo Mistakes](#9-undo-mistakes)
10. [Push Rejected ("fetch first")](#10-push-rejected-fetch-first)
11. [Branches (for later)](#11-branches-for-later)
12. [Avoid These](#12-avoid-these)

## 1. Check Where You Are

| Command | What it does |
|---|---|
| `git status` | What changed, what's staged, and whether you're in sync with GitHub. |
| `git remote -v` | Which GitHub repo this folder is connected to. |
| `git rev-parse --show-toplevel` | Which folder is the repo. Use this when a project sits inside another repo (like ChronoSuite inside Java). |
| `git log --oneline -5` | Your last 5 commits, one per line. |
| `git diff` | The exact lines you changed that aren't staged yet. |

## 2. Everyday: Save and Upload

**Normal routine:**

```bash
git status
git add .
git commit -m "<message>"
git push
```

| Command | What it does |
|---|---|
| `git add .` | Stage all changes in this folder for the next commit. |
| `git add <file>` | Stage only one file. |
| `git commit -m "<message>"` | Save a snapshot with a message. Add a second `-m "..."` for details. |
| `git push` | Upload your commits to GitHub. |
| `git pull` | Download the newest changes from GitHub. |

## 3. Download a Project

| Command | What it does |
|---|---|
| `git clone <url>` | Copy a GitHub repo onto your computer (creates the folder for you). |
| `cd <folder>` | Go into the folder you just cloned. |

## 4. Upload a Brand-New Project

> [!IMPORTANT]
> Create the repo on GitHub **first**, and leave it empty (no README, no `.gitignore`), or the first push gets rejected.

| Step | Command | What it does |
|---|---|---|
| 1 | `git init -b main` | Turn the folder into a git repo with a branch called `main`. |
| 2 | `git add .` | Stage everything. |
| 3 | `git commit -m "Initial commit"` | First snapshot. |
| 4 | `git remote add origin <url>` | Connect to the GitHub repo. |
| 5 | `git push -u origin main` | First upload. `-u` remembers the link, so next time just `git push`. |

## 5. Connect a Folder to a Repo That Already Exists

Use this after restoring a project from a ZIP, or for a project folder inside another repo.

| Step | Command | What it does |
|---|---|---|
| 1 | `git init -b main` | Make the folder its own repo. |
| 2 | `git remote add origin <url>` | Link it to the GitHub repo. |
| 3 | `git fetch origin` | Download GitHub's history. Doesn't touch your files. |
| 4 | `git reset origin/main` | Attach your files to that history. Your files stay as they are. |
| 5 | `git branch --set-upstream-to=origin/main` | So plain `git push` / `git pull` know where to go. |

## 6. Change or Fix the Connection

> [!WARNING]
> If `git remote -v` shows the **wrong** repo because the folder is inside another repo, don't use `set-url`. Use [Section 5](#5-connect-a-folder-to-a-repo-that-already-exists) instead.

| Command | What it does |
|---|---|
| `git remote set-url origin <url>` | Point the current repo at a different GitHub URL (for example, after renaming a repo). |
| `git remote remove origin` | Remove the GitHub link completely. |

## 7. Ignore Files (.gitignore)

> [!NOTE]
> `.gitignore` only affects **new** files. Anything already pushed needs `git rm --cached`, then commit and push.

**Lines to put in `.gitignore`:**

| Line | What it does |
|---|---|
| `/Saves/` | Ignore a folder at the top of the repo. |
| `*.class` | Ignore every file ending in `.class`. |

**Commands to stop tracking files:**

| Command | What it does |
|---|---|
| `git rm -r --cached <folder>` | Stop tracking a folder that's already on GitHub. It stays on your computer. |
| `git rm --cached <file>` | Same, for one file. |

## 8. Remove From GitHub, Keep on Your Computer

> [!CAUTION]
> Always double-check `--cached`. Without it, `git rm` deletes the file from your computer too.

1. Remove it from the repo. `-r` means everything inside the folder too, and `--cached` keeps it on your computer (it stays in IntelliJ).

   ```bash
   git rm -r --cached <folder>   # a folder
   git rm --cached <file>        # a single file
   ```

2. Add `/<folder>/` or `<file>` to `.gitignore`, or the next `git add .` puts it right back.
3. Stage the updated `.gitignore`:

   ```bash
   git add .gitignore
   ```

4. Save the change:

   ```bash
   git commit -m "Stop tracking <folder>"
   ```

5. Upload. It's now gone from GitHub but still on your computer:

   ```bash
   git push
   ```

**Examples:**

| Command | What it does |
|---|---|
| `git rm -r --cached .idea` | Remove IntelliJ's `.idea` folder from GitHub (then add `.idea/` to `.gitignore`). |
| `git rm -r --cached "My Folder"` | Names with spaces need quotes. |

## 9. Undo Mistakes

| Command | What it does |
|---|---|
| `git restore <file>` | Throw away your unsaved changes to a file (back to the last commit). **Can't be undone.** |
| `git restore --staged <file>` | Un-stage a file (undo `git add`). Your changes stay. |
| `git commit --amend -m "<message>"` | Fix the message of your last commit (only if you haven't pushed yet). |
| `git reset --soft HEAD~1` | Undo the last commit but keep all the changes. Only if not pushed yet. |

## 10. Push Rejected ("fetch first")

| Command | What it does |
|---|---|
| `git pull origin main --no-rebase` | Merge GitHub's changes into yours, then push again. |
| `git pull origin main --no-rebase --allow-unrelated-histories` | Use this if git says "refusing to merge unrelated histories" (for example, the GitHub repo has a README you don't have). |
| `git push` | Try again after the pull. |

## 11. Branches (for later)

| Command | What it does |
|---|---|
| `git branch` | List your branches. The `*` shows where you are. |
| `git switch -c <name>` | Create a new branch and move to it (try new features safely). |
| `git switch main` | Go back to `main`. |
| `git merge <name>` | Bring a branch's changes into the branch you're on. |

## 12. Avoid These

| Command | Why |
|---|---|
| `git push --force` | Overwrites GitHub with your copy and can delete other work for good. Pull first instead. |
| `git reset --hard` | Deletes your uncommitted changes for good. |
| `git rm <file>` (no `--cached`) | Deletes the file from your computer too. Use `git rm --cached` to keep it. |
| `git add .` (without `.gitignore`) | Can upload saves, passwords, `.idea/` and `.class` files. Make the `.gitignore` first. |