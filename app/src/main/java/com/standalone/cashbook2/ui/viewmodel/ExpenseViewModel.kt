package com.standalone.cashbook2.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.standalone.cashbook2.db.data.Expense
import com.standalone.cashbook2.db.data.ExpenseRepository
import kotlinx.coroutines.flow.Flow

class ExpenseViewModel(private val repository: ExpenseRepository) : ViewModel() {
    val allExpenses: Flow<List<Expense>> = repository.allExpenses

    suspend fun insertOrUpdate(expense: Expense) {
        repository.insertOrUpdate(expense)
    }

    suspend fun delete(expense: Expense) {
        repository.delete(expense)
    }
}