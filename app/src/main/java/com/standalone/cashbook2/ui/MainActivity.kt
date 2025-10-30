package com.standalone.cashbook2.ui

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.standalone.cashbook2.MyApplication
import com.standalone.cashbook2.R
import com.standalone.cashbook2.ui.viewmodel.ExpenseViewModel
import com.standalone.cashbook2.ui.viewmodel.ExpenseViewModelFactory
import com.standalone.cashbook2.utils.ext.LifecycleExt.observe

class MainActivity : AppCompatActivity() {
    private lateinit var viewModel: ExpenseViewModel
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupViewModel()
        setupUI()
        setupObservers()
    }

    private fun setupViewModel() {
        val application = this.application as MyApplication
        val factory = ExpenseViewModelFactory(application.repository)
        viewModel = ViewModelProvider(this, factory)[ExpenseViewModel::class.java]
    }

    private fun setupUI() {

    }

    private fun setupObservers() {
        viewModel.allExpenses.observe(this) { expenses ->
            // Update UI with the list of expenses
        }

    }


}