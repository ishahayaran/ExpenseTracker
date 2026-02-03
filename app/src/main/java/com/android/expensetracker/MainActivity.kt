package com.android.expensetracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.android.expensetracker.navigation.ExpenseNavGraph
import com.android.expensetracker.viewmodel.ExpenseViewModel
import com.android.expensetracker.viewmodel.ExpenseViewModelFactory

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val app = application as ExpenseApp
        setContent {
            val viewModel: ExpenseViewModel = viewModel(
                factory = ExpenseViewModelFactory(app.repository)
            )

            ExpenseNavGraph(viewModel = viewModel)
        }
    }
}

