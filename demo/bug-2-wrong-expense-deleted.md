# Bug: the wrong expense is deleted

## Steps to reproduce

1. Start the app.
2. Select the "Transport" category.
3. Click ✕ next to "Monthly pass".
4. Go back to "All".

## Actual result

"Monthly pass" is still in the list, and "Brunch at a cafe" is gone.

The same kind of problem happens without a category filter after switching to the previous month.

## Expected result

The app deletes the expense whose ✕ was clicked, whatever month and category are selected.

## Acceptance criteria

- Deleting works correctly for any combination of month and category.
- If two expenses are identical (title, amount, category, date), only one of them is deleted.
- A test reproduces the bug.
