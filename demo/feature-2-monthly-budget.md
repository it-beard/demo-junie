# Feature: monthly budget

As a user, I want to set a monthly budget so that I can see how much I can still spend.

## What to do

Add a "Budget" section with an amount field and an indicator to the right panel.

## Acceptance criteria

- One budget applies to every month. It can be changed or removed.
- The section shows the amount spent, the amount left, and a progress bar.
- The bar is green below 80%, yellow from 80% to 100% inclusive, and red above 100%.
- When the budget is exceeded, "Over budget by …" replaces the amount left.
- The budget is compared with all expenses of the month, even when a single category is selected.
- Tests cover the calculation of the amount left and the budget status.
