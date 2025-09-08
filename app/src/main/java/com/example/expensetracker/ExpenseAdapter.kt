package com.example.expensetracker

import android.app.AlertDialog
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView

class ExpenseAdapter(
    private var expenses: MutableList<Expense>,
    private val context: Context,
    private val db: ExpenseDatabaseHelper
) : RecyclerView.Adapter<ExpenseAdapter.ExpenseViewHolder>() {

    inner class ExpenseViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val category: TextView = view.findViewById(R.id.txtCategory)
        val amount: TextView = view.findViewById(R.id.txtAmount)
        val date: TextView = view.findViewById(R.id.txtDate)
        val note: TextView = view.findViewById(R.id.txtNote)
        val root: View = view.findViewById(R.id.expenseItemRoot)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ExpenseViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_expense, parent, false)
        return ExpenseViewHolder(view)
    }

    override fun getItemCount(): Int = expenses.size

    override fun onBindViewHolder(holder: ExpenseViewHolder, position: Int) {
        val expense = expenses[position]
        holder.category.text = expense.category
        holder.amount.text = "₹${expense.amount}"
        holder.date.text = expense.date
        holder.note.text = expense.note

        // Long press to delete
        holder.root.setOnLongClickListener {
            AlertDialog.Builder(context)
                .setTitle("Delete Expense")
                .setMessage("Are you sure you want to delete this expense?")
                .setPositiveButton("Yes") { _, _ ->
                    db.deleteExpense(expense.id)
                    expenses.removeAt(position)
                    notifyItemRemoved(position)
                    Toast.makeText(context, "Deleted", Toast.LENGTH_SHORT).show()
                }
                .setNegativeButton("No", null)
                .show()
            true
        }
    }

    fun getTotalAmount(): Double {
        return expenses.sumOf { it.amount }
    }
}
