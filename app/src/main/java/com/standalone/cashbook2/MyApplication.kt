package com.standalone.cashbook2

import android.app.Application
import com.standalone.cashbook2.db.data.AppDatabase
import com.standalone.cashbook2.db.data.ExpenseRepository

class MyApplication : Application() {
    private val database by lazy { AppDatabase.getInstance(this) }
    val repository by lazy { ExpenseRepository(database.expenseDao()) }
}