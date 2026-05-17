package com.luka.wealthtracker

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.fragment.app.setFragmentResult
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

class InputFragment : Fragment() {

    companion object {
        const val REQUEST_KEY = "lb_li_wealth_request"
        const val KEY_INCOME = "lb_li_key_income"
        const val KEY_EXPENSES = "lb_li_key_expenses"
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_input, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tilIncome = view.findViewById<TextInputLayout>(R.id.lb_li_til_income)
        val tilExpenses = view.findViewById<TextInputLayout>(R.id.lb_li_til_expenses)
        val etIncome = view.findViewById<TextInputEditText>(R.id.lb_li_et_income)
        val etExpenses = view.findViewById<TextInputEditText>(R.id.lb_li_et_expenses)
        val btnSave = view.findViewById<MaterialButton>(R.id.lb_li_btn_save)

        btnSave.setOnClickListener {
            val incomeText = etIncome.text?.toString()?.trim().orEmpty()
            val expensesText = etExpenses.text?.toString()?.trim().orEmpty()

            tilIncome.error = null
            tilExpenses.error = null

            var isValid = true
            if (incomeText.isEmpty()) {
                tilIncome.error = "Please enter income"
                isValid = false
            }
            if (expensesText.isEmpty()) {
                tilExpenses.error = "Please enter expenses"
                isValid = false
            }
            if (!isValid) return@setOnClickListener

            val income = incomeText.toDoubleOrNull()
            val expenses = expensesText.toDoubleOrNull()

            if (income == null || income < 0) {
                tilIncome.error = "Invalid number"
                return@setOnClickListener
            }
            if (expenses == null || expenses < 0) {
                tilExpenses.error = "Invalid number"
                return@setOnClickListener
            }

            setFragmentResult(
                REQUEST_KEY,
                bundleOf(
                    KEY_INCOME to income,
                    KEY_EXPENSES to expenses
                )
            )

            btnSave.text = "✓ Saved — swipe to Analytics"
        }
    }
}
