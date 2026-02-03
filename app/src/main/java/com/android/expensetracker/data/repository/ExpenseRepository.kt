package com.android.expensetracker.data.repository

import com.android.expensetracker.data.local.ExpenseDao
import com.android.expensetracker.data.local.ExpenseEntity
import kotlinx.coroutines.flow.Flow

class ExpenseRepository(private val dao: ExpenseDao) {

    val expenses: Flow<List<ExpenseEntity>> = dao.getAllExpenses()

    suspend fun addExpense(expense: ExpenseEntity) {
        dao.insertExpense(expense)
    }

    suspend fun insertExpense(expense: ExpenseEntity) {
        dao.insertExpense(expense)
    }


    suspend fun deleteAll() {
        dao.deleteAll()
    }

    fun getAllExpenses(): Flow<List<ExpenseEntity>> {
        return dao.getAllExpenses()
    }

    suspend fun deleteExpense(expense: ExpenseEntity) {
        dao.deleteExpense(expense)
    }
}
