package com.android.expensetracker.ui.screens

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.android.expensetracker.data.local.ExpenseEntity

@Preview(showBackground = true)
@Composable
fun ExpenseListScreenPreview() {
    ExpenseListContent(
        expenses = listOf(
            ExpenseEntity(1, "Coffee", 120.0, "Food"),
            ExpenseEntity(2, "Uber", 300.0, "Travel"),
            ExpenseEntity(3, "Groceries", 800.0, "Home")
        ),
        onAddClick = {},
        onDelete = {}
    )
}
