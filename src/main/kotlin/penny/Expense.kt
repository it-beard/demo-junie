package penny

import java.time.LocalDate

enum class Category(val title: String, val emoji: String) {
    FOOD("Food", "🍎"),
    TRANSPORT("Transport", "🚌"),
    HOME("Home", "🏠"),
    FUN("Fun", "🎸"),
    OTHER("Other", "📦"),
}

/** [amount] is stored in cents. */
data class Expense(
    val title: String,
    val amount: Long,
    val category: Category,
    val date: LocalDate,
)
