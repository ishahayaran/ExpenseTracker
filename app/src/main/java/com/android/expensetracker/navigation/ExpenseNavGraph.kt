package com.android.expensetracker.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.android.expensetracker.ui.screens.AddEditExpenseScreen
import com.android.expensetracker.ui.screens.ExpenseListScreen
import com.android.expensetracker.viewmodel.ExpenseViewModel


/**
 * App navigation graph
 */
@Composable
fun ExpenseNavGraph(
    viewModel: ExpenseViewModel
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.ExpenseList.route
    ) {

        // Expense List Screen
        composable(Screen.ExpenseList.route) {
            ExpenseListScreen(
                viewModel = viewModel,
                onAddClick = {
                    navController.navigate(Screen.AddExpense.route)
                }
            )
        }

        // Add Expense Screen
        composable(Screen.AddExpense.route) {
            AddEditExpenseScreen (
                viewModel = viewModel,
                onBack = {
                    navController.popBackStack()
                },
            )
        }

        // Edit Expense Screen
        composable(
            route = Screen.EditExpense.route,
            arguments = listOf(
                navArgument("expenseId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->

            val expenseId =
                backStackEntry.arguments?.getInt("expenseId") ?: -1

            AddEditExpenseScreen (
                viewModel = viewModel,
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
