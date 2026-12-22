# Feature: keep expenses between launches

As a user, I want my expenses to still be there after I close the app.

## What to do

Save expenses to `~/.penny/expenses.json` and load them on startup.

## Acceptance criteria

- The file is updated after every added or deleted expense.
- If the file does not exist, the app opens with the sample data, as it does now.
- If the user deletes every expense, the list is still empty after a restart.
- If the file is corrupted, the app does not crash, and the file is kept next to the original as `expenses.json.bak`.
- Reading and writing are separate from the UI.
- Tests use a temporary folder and never touch the user's real file.
