package penny

import java.time.LocalDate
import java.time.YearMonth

/** Demo expenses, generated relative to [today] so the app never opens empty. */
fun sampleExpenses(today: LocalDate = LocalDate.now()): List<Expense> {
    val current = YearMonth.from(today)
    val previous = current.minusMonths(1)
    val lastYear = current.minusYears(1)

    fun YearMonth.day(day: Int): LocalDate =
        if (this == current) atDay(minOf(day, today.dayOfMonth)) else atDay(day)

    return listOf(
        Expense("Brunch at a cafe", 1850, Category.FOOD, current.day(20)),
        Expense("Concert tickets", 9000, Category.FUN, current.day(18)),
        Expense("Weekly groceries", 12640, Category.FOOD, current.day(15)),
        Expense("Monthly pass", 6200, Category.TRANSPORT, current.day(10)),
        Expense("Internet", 3900, Category.HOME, current.day(5)),
        Expense("Coffee", 650, Category.FOOD, current.day(3)),
        Expense("Taxi", 1420, Category.TRANSPORT, previous.day(27)),
        Expense("Lamp", 5500, Category.HOME, previous.day(19)),
        Expense("Book", 3200, Category.OTHER, previous.day(12)),
        Expense("Groceries", 8730, Category.FOOD, previous.day(8)),
        Expense("New bicycle", 145000, Category.FUN, lastYear.day(14)),
    )
}
