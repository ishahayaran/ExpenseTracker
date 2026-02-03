package com.android.expensetracker.navigation

sealed class Screen(val route: String) {

    object ExpenseList : Screen("expense_list")

    object AddExpense : Screen("add_expense")

    object EditExpense : Screen("edit_expense/{expenseId}") {
        fun createRoute(expenseId: Int): String {
            return "edit_expense/$expenseId"
        }
    }
}
