package penny

import java.math.BigDecimal
import java.math.RoundingMode

private val MAX_AMOUNT = BigDecimal(1_000_000_000)

/** Parses user input in euros into cents. Returns null if the input is not a valid positive amount. */
fun parseAmount(input: String): Long? {
    val normalized = input.replace(" ", "").replace(",", "")
    val euros = normalized.toBigDecimalOrNull() ?: return null
    if (euros > MAX_AMOUNT) return null
    val cents = euros.movePointRight(2).setScale(0, RoundingMode.HALF_UP).toLong()
    return cents.takeIf { it > 0 }
}

/** Formats cents for display: 123450 -> "1 234,50 €". */
fun formatAmount(cents: Long): String {
    val euros = (cents / 100).toString().reversed().chunked(3).joinToString(" ").reversed()
    val remainder = (cents % 100).toString().padStart(2, '0')
    return "$euros,$remainder €"
}
