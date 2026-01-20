package com.example.walletnanban.ui.expense

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.walletnanban.ui.components.DropdownMenuBox
@Composable
fun AddExpenseScreen(
    navController: NavController,
    onSave: (
        amount: Int,
        category: String,
        description: String,
        paymentMethod: String,
        expenseDate: String
    ) -> Unit
) {
    var amount by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var paymentMethod by remember { mutableStateOf("") }

    val categories = listOf("Food", "Travel", "Shopping", "Bills", "Other")
    val paymentMethods = listOf("Cash", "UPI", "Card", "Net Banking")

    val today = remember {
        java.time.LocalDate.now().toString()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Top
    ) {

        Text(
            text = "Add Expense",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = amount,
            onValueChange = { amount = it },
            label = { Text("Amount") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        DropdownMenuBox(
            label = "Category",
            options = categories,
            selected = category,
            onSelect = { category = it },
            modifier = Modifier.fillMaxWidth(0.8f)
        )

        Spacer(Modifier.height(16.dp))

        DropdownMenuBox(
            label = "Payment Method",
            options = paymentMethods,
            selected = paymentMethod,
            onSelect = { paymentMethod = it },
            modifier = Modifier.fillMaxWidth(0.8f)
        )

        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text("Description") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(24.dp))

        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = {
                val amt = amount.toIntOrNull()
                if (
                    amt != null &&
                    category.isNotBlank() &&
                    paymentMethod.isNotBlank()
                ) {
                    // ✅ CALL onSave ONLY
                    onSave(
                        amt,
                        category,
                        description,
                        paymentMethod,
                        today
                    )
                }
            }
        ) {
            Text("Save Expense")
        }
    }
}
