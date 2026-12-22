package penny

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class MoneyTest {
    @Test
    fun `parses whole and fractional amounts`() {
        assertEquals(1200, parseAmount("12"))
        assertEquals(1250, parseAmount("12.50"))
        assertEquals(120000, parseAmount("1 200"))
    }

    @Test
    fun `rejects invalid amounts`() {
        listOf("", "abc", "0", "-5").forEach { assertNull(parseAmount(it), "input: '$it'") }
    }

    @Test
    fun `formats cents`() {
        assertEquals("0,05 €", formatAmount(5))
        assertEquals("1 234,50 €", formatAmount(123450))
    }
}
