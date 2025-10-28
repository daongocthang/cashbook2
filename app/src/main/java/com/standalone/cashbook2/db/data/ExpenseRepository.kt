package com.standalone.cashbook2.db.data

import kotlinx.coroutines.flow.Flow

class ExpenseRepository(private val expenseDao: ExpenseDao) {
    val allExpenses: Flow<List<Expense>> = expenseDao.getAll()

    suspend fun insertOrUpdate(expense: Expense) {
        expenseDao.insertOrUpdate(expense)
    }

    suspend fun delete(expense: Expense) {
        expenseDao.delete(expense)
    }
}