# Penny

A small expense tracker built with Kotlin and Compose Desktop. This is a demo project for showing how the [Junie](https://www.jetbrains.com/junie/) coding agent works.

![Main window](docs/screenshot.png)

## Running on macOS

You need JDK 21 or newer:

```sh
brew install openjdk@21
```

Run the app:

```sh
./run.sh
```

Run the tests:

```sh
./run.sh test
```

`run.sh` finds the Homebrew JDK and passes its arguments to `./gradlew`.

Expenses are kept in memory only, so every launch starts with the same sample data.

## Tasks for Junie

The project has known bugs. They are described in the [demo](demo) folder, along with new features to build:

| Task | Summary |
| --- | --- |
| [bug-1](demo/bug-1-comma-in-amount.md) | An amount with a comma becomes 100 times larger |
| [bug-2](demo/bug-2-wrong-expense-deleted.md) | The wrong expense is deleted |
| [bug-3](demo/bug-3-last-year-expenses.md) | Last year's expenses appear in the current month |
| [feature-1](demo/feature-1-search.md) | Search expenses |
| [feature-2](demo/feature-2-monthly-budget.md) | Monthly budget |
| [feature-3](demo/feature-3-save-to-file.md) | Keep expenses between launches |

Example prompt: `Complete the task in demo/bug-1-comma-in-amount.md`

## Structure

- `src/main/kotlin/penny`: model, storage, and amount handling
- `src/main/kotlin/penny/ui`: user interface
- `src/test/kotlin/penny`: tests
