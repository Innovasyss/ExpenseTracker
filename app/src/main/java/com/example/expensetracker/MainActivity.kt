package com.example.expensetracker

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    private lateinit var db: ExpenseDatabaseHelper
    private lateinit var recyclerView: RecyclerView
    private lateinit var txtTotal: TextView
    private lateinit var adapter: ExpenseAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        db = ExpenseDatabaseHelper(this)

        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        txtTotal = findViewById(R.id.txtTotal) // Add a TextView in activity_main.xml for this

        val btnAdd: Button = findViewById(R.id.btnAddExpense)
        btnAdd.setOnClickListener {
            startActivity(Intent(this, AddExpenseActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        val expenses = db.getAllExpenses().toMutableList()
        adapter = ExpenseAdapter(expenses, this, db)
        recyclerView.adapter = adapter

        val total = adapter.getTotalAmount()
        txtTotal.text = "Total: ₹$total"
    }
}
