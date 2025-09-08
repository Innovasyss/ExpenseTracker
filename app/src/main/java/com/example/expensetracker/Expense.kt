package com.example.expensetracker

data class Expense(
    val id: Int,
    val amount: Double,
    val category: String,
    val note: String,
    val date: String
)
