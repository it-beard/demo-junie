package penny.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import penny.Category
import penny.ExpenseStore
import java.time.LocalDate
import java.time.YearMonth

private val MONTHS = listOf(
    "January", "February", "March", "April", "May", "June",
    "July", "August", "September", "October", "November", "December",
)

private val AppColors = lightColorScheme(
    primary = Color(0xFFB3261E),
    secondaryContainer = Color(0xFFF9DEDC),
    background = Color(0xFFFAF7F5),
    surface = Color(0xFFFAF7F5),
)

@Composable
fun App(store: ExpenseStore, today: LocalDate = LocalDate.now()) {
    var month by remember { mutableStateOf(YearMonth.from(today)) }
    var category by remember { mutableStateOf<Category?>(null) }
    val expenses = store.find(month, category)

    MaterialTheme(colorScheme = AppColors) {
        Surface(Modifier.fillMaxSize()) {
            Column(Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Text("Penny", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.weight(1f))
                    MonthSwitcher(month, onChange = { month = it })
                }
                CategoryFilter(category, onChange = { category = it })
                Row(Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(24.dp)) {
                    Column(Modifier.weight(3f), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        AddExpenseForm(today, onAdd = store::add)
                        ExpenseList(expenses, onDelete = store::removeAt, modifier = Modifier.weight(1f))
                    }
                    Summary(expenses, Modifier.weight(2f))
                }
            }
        }
    }
}

@Composable
private fun MonthSwitcher(month: YearMonth, onChange: (YearMonth) -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        TextButton(onClick = { onChange(month.minusMonths(1)) }) { Text("←") }
        Text(
            "${MONTHS[month.monthValue - 1]} ${month.year}",
            Modifier.width(150.dp),
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.titleMedium,
        )
        TextButton(onClick = { onChange(month.plusMonths(1)) }) { Text("→") }
    }
}

@Composable
private fun CategoryFilter(selected: Category?, onChange: (Category?) -> Unit) {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        FilterChip(selected == null, onClick = { onChange(null) }, label = { Text("All") })
        Category.entries.forEach {
            FilterChip(selected == it, onClick = { onChange(it) }, label = { Text("${it.emoji} ${it.title}") })
        }
    }
}
