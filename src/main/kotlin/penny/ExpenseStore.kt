package penny

import androidx.compose.runtime.mutableStateListOf
import java.time.YearMonth

/** In-memory storage of expenses, always sorted from newest to oldest. */
class ExpenseStore(initial: List<Expense> = emptyList()) {
    private val items = mutableStateListOf<Expense>()

    val all: List<Expense> get() = items

    init {
        initial.forEach(::add)
    }

    fun add(expense: Expense) {
        val position = items.indexOfFirst { it.date <= expense.date }
        if (position == -1) items.add(expense) else items.add(position, expense)
    }

    fun removeAt(index: Int) {
        items.removeAt(index)
    }

    /** Expenses for the given month, optionally limited to a single category. */
    fun find(month: YearMonth, category: Category? = null): List<Expense> =
        items.filter { it.date.month == month.month && (category == null || it.category == category) }
}

fun List<Expense>.total(): Long = sumOf { it.amount }

/** Totals per category, largest first. Categories without expenses are omitted. */
fun List<Expense>.totalsByCategory(): List<Pair<Category, Long>> =
    groupBy { it.category }
        .map { (category, expenses) -> category to expenses.total() }
        .sortedByDescending { (_, total) -> total }
