package penny

import java.time.LocalDate
import java.time.YearMonth
import kotlin.test.Test
import kotlin.test.assertEquals

class ExpenseStoreTest {
    private val coffee = Expense("Coffee", 500, Category.FOOD, LocalDate.of(2026, 5, 3))
    private val bus = Expense("Bus", 200, Category.TRANSPORT, LocalDate.of(2026, 5, 10))
    private val lunch = Expense("Lunch", 1500, Category.FOOD, LocalDate.of(2026, 4, 20))
    private val store = ExpenseStore(listOf(coffee, lunch, bus))

    @Test
    fun `keeps expenses sorted from newest to oldest`() {
        assertEquals(listOf(bus, coffee, lunch), store.all)
    }

    @Test
    fun `finds expenses by month and category`() {
        val may = YearMonth.of(2026, 5)
        assertEquals(listOf(bus, coffee), store.find(may))
        assertEquals(listOf(coffee), store.find(may, Category.FOOD))
    }

    @Test
    fun `removes an expense`() {
        store.removeAt(0)
        assertEquals(listOf(coffee, lunch), store.all)
    }

    @Test
    fun `calculates totals by category`() {
        assertEquals(2200, store.all.total())
        assertEquals(
            listOf(Category.FOOD to 2000L, Category.TRANSPORT to 200L),
            store.all.totalsByCategory(),
        )
    }
}
