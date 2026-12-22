package penny.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import penny.Category
import penny.Expense
import penny.parseAmount
import java.time.LocalDate

@Composable
fun AddExpenseForm(today: LocalDate, onAdd: (Expense) -> Unit) {
    var title by remember { mutableStateOf("") }
    var amountText by remember { mutableStateOf("") }
    var category by remember { mutableStateOf(Category.FOOD) }
    val amount = parseAmount(amountText)

    Card(colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("What for") },
                    singleLine = true,
                    modifier = Modifier.weight(2f),
                )
                OutlinedTextField(
                    value = amountText,
                    onValueChange = { amountText = it },
                    label = { Text("Amount, €") },
                    singleLine = true,
                    isError = amountText.isNotBlank() && amount == null,
                    modifier = Modifier.weight(1f),
                )
            }
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                CategoryPicker(category, onChange = { category = it })
                Button(
                    enabled = title.isNotBlank() && amount != null,
                    onClick = {
                        if (amount != null) {
                            onAdd(Expense(title.trim(), amount, category, today))
                            title = ""
                            amountText = ""
                        }
                    },
                ) { Text("Add") }
            }
        }
    }
}

@Composable
private fun CategoryPicker(selected: Category, onChange: (Category) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    Box {
        OutlinedButton(onClick = { expanded = true }) { Text("${selected.emoji} ${selected.title} ▾") }
        DropdownMenu(expanded, onDismissRequest = { expanded = false }) {
            Category.entries.forEach {
                DropdownMenuItem(
                    text = { Text("${it.emoji} ${it.title}") },
                    onClick = {
                        onChange(it)
                        expanded = false
                    },
                )
            }
        }
    }
}
