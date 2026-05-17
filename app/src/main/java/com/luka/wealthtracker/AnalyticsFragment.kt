package com.luka.wealthtracker

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.setFragmentResultListener

class AnalyticsFragment : Fragment() {

    private val wealthManager = WealthManager()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_analytics, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tvIncome = view.findViewById<TextView>(R.id.lb_li_tv_income_value)
        val tvExpenses = view.findViewById<TextView>(R.id.lb_li_tv_expenses_value)
        val tvBalance = view.findViewById<TextView>(R.id.lb_li_tv_balance_value)
        val tvSavings = view.findViewById<TextView>(R.id.lb_li_tv_savings_value)
        val tvRatio = view.findViewById<TextView>(R.id.lb_li_tv_ratio_value)

        setFragmentResultListener(InputFragment.REQUEST_KEY) { _, bundle ->
            val income = bundle.getDouble(InputFragment.KEY_INCOME, 0.0)
            val expenses = bundle.getDouble(InputFragment.KEY_EXPENSES, 0.0)

            val balance = wealthManager.calculateBalance(income, expenses)
            val savings = wealthManager.calculateFinalSavings(income, expenses)
            val ratio = wealthManager.calculateExpenseRatio(income, expenses)

            tvIncome.text = "%.2f ₾".format(income)
            tvExpenses.text = "%.2f ₾".format(expenses)
            tvBalance.text = "%.2f ₾".format(balance)
            tvSavings.text = "%.2f ₾".format(savings)
            tvRatio.text = "%.1f%%".format(ratio)
        }
    }
}
