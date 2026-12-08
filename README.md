**1. Introduction to Git & GitHub **

**What is Git? **
Git is a free, open-source, distributed version control system (VCS). 

**Why use Git? **
Track code changes. 
Restore previous versions. 
Work with multiple developers. 
Create branches for new features. 
Merge different code changes. 
Maintain project history. 

**Git installation **
Download from the official website: https://git-scm.com/downloads 

**Check installation: **
git --version 

**Configure Git **
git config --global user.name "Your Name" 
git config --global user.email "you@example.com" 
git config --list 

**GitHub **
GitHub is a cloud-based development platform built around Git. 

**Main GitHub features **
Repositories 
Branches 
Pull requests 
Issues 
Forks 
Actions 
Releases 
Projects 
Discussions 
Code review 

**Official website:** https://github.com 

**GitHub Basic Workflow **
Create a GitHub account: Visit GitHub and sign up. 
Create a repository: Choose a repository name and visibility. 
Clone the repository: git clone <URL> 
Create or edit files: Work on your local project. 
Stage changes: git add . 
Commit changes: git commit -m "Add project files" 
Push to GitHub: git push origin main 
Create a pull request: Propose merging your branch into the target branch. 
Review and merge: Collaborators review and approve the changes. 

**GitHub README.md **
A README file explains what your project does. Common sections: 

# Project Name 
 
## Description 
Explain your project. 
 
## Features 
- Feature 1 
- Feature 2 
 
## Installation 
Installation instructions. 
 
## Usage 
How to use the project. 
 
## Technologies Used 
- HTML 
- CSS 
- JavaScript 
 
## Screenshots 
Add project screenshots. 
 
## Author 
Your name. 
 

## License 
MIT 

2. Git Repository Setup 

**Command**                                               **Purpose** 
git init                                                 Create a new repository 
git clone <URL>                                          Copy an existing repository 
git config                                               Configure Git 
git remote -v                                            View remote repositories 
git remote add origin <URL>                              Connect remote repository 
git status                                               Check repository status 
git help                                                 Get Git help 

**Example:** 
mkdir myproject 
cd myproject 
git init 

**3. Git Working Areas** 
Git has three main working areas, plus the remote repository on GitHub: 
Working Directory → (git add) → Staging Area → (git commit) → Local Repository → (git push) → Remote Repository (GitHub) 

**Area**                                                     **Description** 
Working Directory                                            Where you create or edit files 
Staging Area                                                 Changes selected for the next commit 
Local Repository                                             Committed project history 
Remote Repository (GitHub)                                   Project stored online 

4. Git Add & Commit Commands 
Command 

Meaning 

git add . 

Stage all changes in current directory 

git add <file> 

Stage a particular file 

git commit -m "message" 

Create a commit 

git commit -am "message" 

Stage tracked modifications and commit 

git diff 

Show unstaged changes 

git diff --staged 

Show staged changes 

git restore --staged <file> 

Remove file from staging 

Example workflow: 

git add . 
git commit -m "Initial commit" 
git status 

5. Git Branch Management 

What is a branch? 

A branch is an independent development line. It allows developers to work on features without directly changing the main branch. 

Command 

Meaning 

git branch 

List branches 

git branch <name> 

Create branch 

git switch <branch> 

Switch branch 

git switch -c <branch> 

Create and switch branch 

git checkout <branch> 

Switch branch (older method) 

git branch -d <branch> 

Delete merged branch 

git branch -D <branch> 

Force-delete branch 

git branch 
git switch -c feature-login 

After completing your work: 

git switch main 
git merge feature-login 

6. Git Merge & Rebase 

Merge 

Merge combines changes from one branch into another. 

git switch main 
git merge feature-login 

Other commands: 

git merge <branch> 
git merge --abort 

Rebase 

Rebase moves or reapplies commits onto another base commit. 

git switch feature-login 
git rebase main 

Other commands: 

git rebase -i HEAD~3 
git rebase --continue 
git rebase --abort 

Merge vs Rebase 

Merge 

Rebase 

Combines branch histories 

Replays commits onto another base 

Can create merge commit 

Usually creates linear history 

Preserves branch history 

Rewrites commit history 

Generally safe for shared branches 

Avoid rebasing shared public history 

