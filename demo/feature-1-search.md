# Feature: search expenses

As a user, I want to search expenses by title so that I can quickly find the one I need.

## What to do

Add a search field above the expense list.

## Acceptance criteria

- The list is filtered as the user types.
- Letter case and leading or trailing spaces are ignored: ` CAF` finds "Brunch at a cafe".
- Search works together with the selected month and category.
- The total and the category breakdown are calculated from the expenses found.
- If nothing matches, the app shows "Nothing found".
- Tests cover the search logic.
