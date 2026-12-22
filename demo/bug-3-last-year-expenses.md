# Bug: last year's expenses appear in the current month

## Steps to reproduce

1. Start the app.
2. Scroll to the end of the list for the current month.

## Actual result

The list contains "New bicycle" for 1 450,00 €, dated last year. It makes the total and the category breakdown wrong.

## Expected result

Only expenses from the selected month of the selected year are shown.

## Acceptance criteria

- "New bicycle" is not shown in the current month, but it is shown after going back one year.
- The total and the category breakdown include only the selected month.
- A test covers expenses from the same month of different years.
