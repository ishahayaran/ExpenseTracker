package com.android.expensetracker.ui.screens

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.android.expensetracker.data.local.ExpenseEntity
import com.android.expensetracker.ui.components.ExpenseItem


@Composable
fun ExpenseListContent(
    expenses: List<ExpenseEntity>,
    onAddClick: () -> Unit,
    onDelete: (ExpenseEntity) -> Unit
) {
    Scaffold (
        floatingActionButton = {
            FloatingActionButton (onClick = onAddClick) {
                Icon(Icons.Default.Add, contentDescription = "Add")
            }
        }
    ) { padding ->
        LazyColumn(contentPadding = padding) {
            expenses.forEach { expense ->
                item {
                    ExpenseItem (
                        expense = expense,
                        onDelete = { onDelete(expense) }
                    )
                }
            }
        }
    }
}