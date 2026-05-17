package com.luka.wealthtracker


class WealthManager {

    companion object {
        const val K_COEFFICIENT: Double = 17.0 / 24.0
    }

    fun calculateFinalSavings(income: Double, expenses: Double): Double {
        val difference = income - expenses
        return difference * K_COEFFICIENT
    }

    fun calculateBalance(income: Double, expenses: Double): Double {
        return income - expenses
    }

    fun calculateExpenseRatio(income: Double, expenses: Double): Double {
        if (income <= 0.0) return 0.0
        return (expenses / income) * 100.0
    }
}
