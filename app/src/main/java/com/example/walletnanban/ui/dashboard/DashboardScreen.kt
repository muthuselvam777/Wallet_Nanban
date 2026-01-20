package com.example.walletnanban.ui.dashboard

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.walletnanban.viewmodel.DashboardViewModel
import java.time.LocalDate

@Composable
fun DashboardScreen(
    userId: Long,
    viewModel: DashboardViewModel = viewModel()
) {
    val dashboard by viewModel.dashboard.collectAsState()
    val loading by viewModel.loading.collectAsState()

    var month by remember { mutableIntStateOf(LocalDate.now().monthValue) }
    var year by remember { mutableIntStateOf(LocalDate.now().year) }

    // 🔥 FIRST LOAD – CURRENT MONTH
    LaunchedEffect(userId) {
        viewModel.loadCurrent(userId)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Dashboard", fontSize = 24.sp, fontWeight = FontWeight.Bold)

        Spacer(Modifier.height(16.dp))

        /* ✅ MONTH + YEAR – ALWAYS SHOWN */
        Row(modifier = Modifier.fillMaxWidth()) {
            Box(modifier = Modifier.weight(1f)) {
                MonthDropdown(month) {
                    month = it
                    viewModel.loadByMonth(userId, month, year)
                }
            }
            Spacer(Modifier.width(8.dp))
            Box(modifier = Modifier.weight(1f)) {
                YearDropdown(year) {
                    year = it
                    viewModel.loadByMonth(userId, month, year)
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        /* 🔄 LOADING */
        if (loading) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {
            /* ✅ DASHBOARD DATA */
            dashboard?.let { d ->
                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    item {
                        Card(modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)) {
                            Column(Modifier.padding(16.dp)) {
                                Text("Salary: ₹${d.salary}")
                                Text("Total Expense: ₹${d.totalExpense}")
                                Divider(Modifier.padding(vertical = 8.dp))
                                Text(
                                    "Remaining: ₹${d.remaining}",
                                    fontWeight = FontWeight.Bold,
                                    color = if (d.remaining.toDouble() >= 0) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
                                )
                            }
                        }
                    }

                    if (d.expenses.isEmpty()) {
                        item {
                            Text("No expenses for this month", modifier = Modifier.padding(8.dp))
                        }
                    } else {
                        items(d.expenses) { expense ->
                            Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                                Row(
                                    modifier = Modifier.padding(16.dp).fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Column {
                                        Text(expense.category, fontWeight = FontWeight.Medium)
                                        Text(expense.expenseDate.toString(), style = MaterialTheme.typography.bodySmall)
                                    }
                                    Text("₹${expense.amount}", fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                }
            } ?: run {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("No data available for the selected period")
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MonthDropdown(selectedMonth: Int, onSelect: (Int) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    val months = (1..12).toList()

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded }
    ) {
        OutlinedTextField(
            value = selectedMonth.toString(),
            onValueChange = {},
            readOnly = true,
            label = { Text("Month") },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            modifier = Modifier.menuAnchor().fillMaxWidth()
        )
        ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            months.forEach { m ->
                DropdownMenuItem(
                    text = { Text(m.toString()) },
                    onClick = {
                        onSelect(m)
                        expanded = false
                    }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun YearDropdown(selectedYear: Int, onSelect: (Int) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    val years = (2020..2030).toList()

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded }
    ) {
        OutlinedTextField(
            value = selectedYear.toString(),
            onValueChange = {},
            readOnly = true,
            label = { Text("Year") },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            modifier = Modifier.menuAnchor().fillMaxWidth()
        )
        ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            years.forEach { y ->
                DropdownMenuItem(
                    text = { Text(y.toString()) },
                    onClick = {
                        onSelect(y)
                        expanded = false
                    }
                )
            }
        }
    }
}
