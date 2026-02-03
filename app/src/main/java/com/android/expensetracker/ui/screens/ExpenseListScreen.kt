package com.android.expensetracker.ui.screens

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.android.expensetracker.ui.components.ExpenseItem
import com.android.expensetracker.viewmodel.ExpenseViewModel

@Composable
fun ExpenseListScreen(
    viewModel: ExpenseViewModel,
    onAddClick: () -> Unit
) {
    val expenses = viewModel.expenses.collectAsStateWithLifecycle().value

    ExpenseListContent(
        expenses = expenses,
        onAddClick = onAddClick,
        onDelete = { viewModel.deleteExpense(it) }
    )
}
