package com.android.expensetracker

import android.app.Application
import com.android.expensetracker.data.local.ExpenseDatabase
import com.android.expensetracker.data.repository.ExpenseRepository

class ExpenseApp : Application() {

    val database by lazy {
        ExpenseDatabase.getDatabase(this)
    }

    val repository by lazy {
        ExpenseRepository(database.expenseDao())
    }
}