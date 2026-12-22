# Bug: an amount with a comma becomes 100 times larger

## Steps to reproduce

1. Start the app.
2. Enter `Coffee` in "What for" and `12,50` in "Amount, €".
3. Click "Add".

## Actual result

The list shows an expense of **1 250,00 €**.

## Expected result

The list shows an expense of **12,50 €**. A comma and a dot both work as the decimal separator.

## Acceptance criteria

- `12,50` and `12.50` give the same amount.
- Amounts with spaces work: `1 200,50` means 1 200,50 €.
- Invalid input such as `1,2,3` is rejected.
- Tests cover these cases.
