package com.expense.tracker.controller;

import com.expense.tracker.model.Transaction;
import com.expense.tracker.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    @Autowired
    private TransactionRepository transactionRepository;

    @GetMapping("/summary")
    public Map<String, Object> getDashboardSummary() {
        List<Transaction> transactions = transactionRepository.findAll();

        double totalIncome = 0;
        double totalExpense = 0;
        Map<String, Double> expenseByCategory = new HashMap<>();

        for (Transaction txn : transactions) {
            if ("income".equalsIgnoreCase(txn.getType())) {
                totalIncome += txn.getAmount();
            } else {
                totalExpense += txn.getAmount();
                String cat = txn.getCategory();
                if (cat != null) {
                    expenseByCategory.put(cat, expenseByCategory.getOrDefault(cat, 0.0) + txn.getAmount());
                }
            }
        }

        Map<String, Object> response = new HashMap<>();
        response.put("totalIncome", totalIncome);
        response.put("totalExpense", totalExpense);
        response.put("totalBalance", totalIncome - totalExpense);
        response.put("expenseByCategory", expenseByCategory);

        return response;
    }
}
