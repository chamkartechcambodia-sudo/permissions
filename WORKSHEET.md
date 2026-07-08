# Contact Picker — Student Worksheet

Name: `______________________`  Date: `______________`

Fill this in as you work. Parts A and B are graded on *honesty*, not on being right the
first time — a wrong prediction that you then corrected is worth more than a blank line.

---

## Part A — Before you code

From the slides. Fill every `______`.

**A1.** Dangerous permissions are declared in the `______________________` file, and they
must additionally be requested `______________________` (when?).

**A2.** If you call a protected API without the permission, the system does not ask the
user anything. Instead it `______________________` — the user sees nothing, and your app
sees a `______________________` exception in Logcat.

**A3.** Since Android 11 (API 30), if the user denies the same permission
`______` time(s), the system automatically treats it as *"don't ask again"* and every
later request is `______________________` without showing a dialog.

**A4.** `shouldShowRequestPermissionRationale()` returns **true** in exactly one
situation: `______________________________________________`.
So "true" really means: *"you may ask again, but you owe the user an explanation first."*

**A5.** It returns **false** in **two** situations that look identical in code but are
opposite in meaning:
  1. `______________________________________________`
  2. `______________________________________________`

**A6.** Because of A5, you cannot use it alone to decide anything. But **inside the
`RequestPermission` result callback**, `false` can only mean number `______` from the list
above — because `______________________________________________`.

**A7.** You must re-check the permission with `checkSelfPermission()` before **every** use,
never cache the answer, because `______________________________________________`
(name at least one way a permission you already had can disappear).

**A8.** In Android 13 (API 33), `______________________________________________` became a
runtime permission for the first time.

---

## Part B — During the lab

For every checkpoint: **write the Prediction BEFORE you press Run.** Then run, and write
what actually happened. If they differ, that difference is the lesson.

### Checkpoint 1 — no permission declared at all

*Run the app as it comes from `lab-start`, before TODO 1. Tap "Load contacts".*

- **Predict:** `______________________________________________`
- **Observed (app):** `______________________________________________`
- **Observed (Logcat):** `______________________________________________`

> **B1.** The system denied you *silently* — the user was never asked, never warned.
> Why doesn't Android show an error to the user here?
>
> `______________________________________________________________________`
> `______________________________________________________________________`

### Checkpoint 2 — launcher + click flow exist, user taps Deny

*Complete TODOs 2 and 3. Run. Tap "Load contacts". In the system dialog, tap **Deny**.*

- **Predict — does the app crash?** `______________________`  Why? `____________________`
- **Observed:** `______________________________________________`

> **B2.** Find the line in `ContactRepository.kt` whose KDoc warned you about exactly this.
> Copy it here:
>
> `______________________________________________________________________`
>
> Whose responsibility is the permission check, according to that comment?
> `______________________`
>
> **B2 (b) — the question TODO 2 sent you here for.** The launcher had to be a
> **property** of the Activity, registered while the Activity is being created — not
> created inside the click listener. What does Android do to your Activity while the
> system permission dialog is on screen, and why does that make a launcher created
> inside `onClick` too late to receive the result?
>
> `______________________________________________________________________`
> `______________________________________________________________________`

### Checkpoint 3 — deny, deny, tap again

*Tap "Load contacts", Deny. Tap again — you should see the rationale dialog, continue,
Deny again. Now tap "Load contacts" a **third** time.*

- **Predict — does the system dialog appear?** `______________________`
- **Predict — what Boolean does the callback receive, and how fast?** `__________________`
- **Observed:** `______________________________________________`

> **B3.** Inside the callback, `isGranted` was `false` **and**
> `shouldShowRequestPermissionRationale()` also returned `false`. One of the two meanings
> from A5 is impossible here. Which one, and why can you be **sure** this means
> "permanently denied" and not "never asked"?
>
> `______________________________________________________________________`
> `______________________________________________________________________`

### Checkpoint 4 — grant it manually and come back

*Tap "OPEN SETTINGS" in the Snackbar (TODO 4). Turn Contacts on. Press Back to return to
the app. Do **not** tap the button.*

- **Predict:** `______________________________________________`
- **Observed:** `______________________________________________`

> **B4.** Which lifecycle method makes the list load automatically?
> `______________________`
>
> What would the UX be without it — describe what the user sees after granting the
> permission in Settings:
>
> `______________________________________________________________________`

---

## Part C — After the lab

### Self-check

Three outcomes. Your app must handle all three. Do not write "yes" unless you actually
saw it happen on the emulator.

| Outcome | My app handles it | How I verified it |
|---|---|---|
| Granted → contacts load | yes / no | `______________________________` |
| Denied, can ask again → rationale dialog | yes / no | `______________________________` |
| Permanently denied → Snackbar + Settings | yes / no | `______________________________` |

Bonus rows — did you check these?

| Edge case | Handled? | Note |
|---|---|---|
| Deny → app does **not** crash | yes / no | `______________________` |
| Rotate the screen while the system dialog is open | yes / no | `______________________` |
| Revoke the permission in Settings while the app is in the background | yes / no | `______________________` |

### Bridge to the You-Do assignment (Photo Note)

Photo Note takes a picture and saves a note about it. It needs **two** permissions:
`CAMERA` and (on older devices) storage access.

**C1.** Which parts of today's code copy over to Photo Note **unchanged**? Be specific —
name the functions.

`______________________________________________________________________`
`______________________________________________________________________`

**C2.** Which parts **must change** because Photo Note requests TWO permissions at once?
Think about: the contract class you register, the type the callback receives, and what
"granted" even means when the user allows one and denies the other.

`______________________________________________________________________`
`______________________________________________________________________`
`______________________________________________________________________`
