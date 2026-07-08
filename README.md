# Contact Picker — Runtime Permission Lab

## What this is

A small Android app that reads the contacts saved on the phone and shows them in a
RecyclerView. Everything except the permission flow is already written for you: the
repository, the adapter, the layouts. Your job is the four TODOs in `MainActivity.kt`
(and one line in `AndroidManifest.xml`) that turn a crashing app into one that asks for
`READ_CONTACTS` properly and survives every way a user can say "no".

## Setup

```bash
git clone <your-classroom-repo-url>
cd contact-picker-lab
git checkout lab-start
```

Open the folder in Android Studio and let Gradle sync.

Run on an emulator with **API 33 or higher**.

> ⚠️ Do not use an API 29 or lower emulator. Older Android does not have the
> "denied twice = don't ask again" behaviour, so Checkpoint 3 — the whole point of
> the lab — will never happen and you will think your code is broken.

## Before you start

Open the emulator's **Contacts** app and add **3–4 fake contacts** (name + phone number).
An empty contact list makes it impossible to tell "permission denied" apart from
"permission granted, nothing to show".

## The 4 TODOs

| # | File | What you do |
|---|------|-------------|
| 1 | `AndroidManifest.xml` | Declare `READ_CONTACTS` — but run the app *before* you do, and read Logcat. |
| 2 | `MainActivity.kt` | Register the permission launcher and handle its three outcomes. |
| 3 | `MainActivity.kt` | On button click: check → rationale → request. |
| 4 | `MainActivity.kt` | Permanently-denied Snackbar + "OPEN SETTINGS" escape hatch. |

Fill in `WORKSHEET.md` as you go. Checkpoints 1–4 are in Part B.

## How to submit

Push to your GitHub Classroom repo. **Commit after each TODO** — one commit per TODO,
four commits minimum. Your commit history is part of the grade: it shows that you ran
the app at each checkpoint instead of pasting the finished solution at the end.

```bash
git add -A
git commit -m "todo 1: declare READ_CONTACTS"
```

## Stuck?

Each checkpoint on `main` is tagged. Compare your starting point with the state you are
trying to reach — you will see only the lines that TODO needs, not the whole solution:

```bash
git diff lab-start checkpoint-2 -- app/
```

Replace `2` with the TODO number you are stuck on. Look at the diff, understand it,
then write it yourself.
