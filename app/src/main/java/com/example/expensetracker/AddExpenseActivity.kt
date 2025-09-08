package com.example.expensetracker

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.*

class AddExpenseActivity : AppCompatActivity() {
    private lateinit var db: ExpenseDatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_expense)

        db = ExpenseDatabaseHelper(this)

        val etAmount: EditText = findViewById(R.id.etAmount)
        val etCategory: EditText = findViewById(R.id.etCategory)
        val etNote: EditText = findViewById(R.id.etNote)
        val btnSave: Button = findViewById(R.id.btnSave)

        btnSave.setOnClickListener {
            val amount = etAmount.text.toString().toDoubleOrNull() ?: 0.0
            val category = etCategory.text.toString()
            val note = etNote.text.toString()
            val date = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date())

            db.insertExpense(amount, category, note, date)
            finish()
        }
    }
}
