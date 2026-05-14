package com.expense.tracker.dto;

import java.util.Map;

public class DashboardSummaryDTO {
    private double totalIncome;
    private double totalExpense;
    private double totalBalance;
    private Map<String, Double> expenseByCategory;

    public DashboardSummaryDTO() {}

    public DashboardSummaryDTO(double totalIncome, double totalExpense, double totalBalance, Map<String, Double> expenseByCategory) {
        this.totalIncome = totalIncome;
        this.totalExpense = totalExpense;
        this.totalBalance = totalBalance;
        this.expenseByCategory = expenseByCategory;
    }

    public double getTotalIncome() {
        return totalIncome;
    }

    public void setTotalIncome(double totalIncome) {
        this.totalIncome = totalIncome;
    }

    public double getTotalExpense() {
        return totalExpense;
    }

    public void setTotalExpense(double totalExpense) {
        this.totalExpense = totalExpense;
    }

    public double getTotalBalance() {
        return totalBalance;
    }

    public void setTotalBalance(double totalBalance) {
        this.totalBalance = totalBalance;
    }

    public Map<String, Double> getExpenseByCategory() {
        return expenseByCategory;
    }

    public void setExpenseByCategory(Map<String, Double> expenseByCategory) {
        this.expenseByCategory = expenseByCategory;
    }
}
