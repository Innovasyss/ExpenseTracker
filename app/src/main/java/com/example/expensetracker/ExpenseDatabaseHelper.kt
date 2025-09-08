package com.example.expensetracker

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class ExpenseDatabaseHelper(context: Context) : SQLiteOpenHelper(context, "expenses.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            "CREATE TABLE expenses (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "amount REAL," +
                    "category TEXT," +
                    "note TEXT," +
                    "date TEXT)"
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS expenses")
        onCreate(db)
    }

    fun insertExpense(amount: Double, category: String, note: String, date: String) {
        val db = writableDatabase
        val values = ContentValues().apply {
            put("amount", amount)
            put("category", category)
            put("note", note)
            put("date", date)
        }
        db.insert("expenses", null, values)
        db.close()
    }

    fun getAllExpenses(): List<Expense> {
        val list = mutableListOf<Expense>()
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM expenses ORDER BY id DESC", null)

        if (cursor.moveToFirst()) {
            do {
                val expense = Expense(
                    cursor.getInt(0),
                    cursor.getDouble(1),
                    cursor.getString(2),
                    cursor.getString(3),
                    cursor.getString(4)
                )
                list.add(expense)
            } while (cursor.moveToNext())
        }
        cursor.close()
        db.close()
        return list
    }

    // --- New function to delete an expense by id ---
    fun deleteExpense(id: Int) {
        val db = writableDatabase
        db.delete("expenses", "id = ?", arrayOf(id.toString()))
        db.close()
    }

    // --- Optional: get total balance ---
    fun getTotalBalance(): Double {
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT SUM(amount) FROM expenses", null)
        var total = 0.0
        if (cursor.moveToFirst()) {
            total = cursor.getDouble(0)
        }
        cursor.close()
        db.close()
        return total
    }
}
