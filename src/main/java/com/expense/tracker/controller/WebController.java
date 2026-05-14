package com.expense.tracker.controller;

import com.expense.tracker.dto.DashboardSummaryDTO;
import com.expense.tracker.model.Transaction;
import com.expense.tracker.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.fasterxml.jackson.databind.ObjectMapper;

@Controller
public class WebController {

    @Autowired
    private TransactionService transactionService;

    @GetMapping("/")
    public String index(Model model) {
        DashboardSummaryDTO summary = transactionService.getDashboardSummary();

        model.addAttribute("transactions", transactionService.getAllTransactions());
        model.addAttribute("totalIncome", summary.getTotalIncome());
        model.addAttribute("totalExpense", summary.getTotalExpense());
        model.addAttribute("totalBalance", summary.getTotalBalance());

        try {
            ObjectMapper mapper = new ObjectMapper();
            model.addAttribute("expenseByCategoryJson", mapper.writeValueAsString(summary.getExpenseByCategory()));
        } catch (Exception e) {
            model.addAttribute("expenseByCategoryJson", "{}");
        }

        model.addAttribute("newTransaction", new Transaction());

        return "index";
    }

    @PostMapping("/transactions/save")
    public String saveTransaction(@ModelAttribute("newTransaction") Transaction txnDetails) {
        Long txnId = txnDetails.getId();
        if (txnId != null) {
            transactionService.updateTransaction(txnId, txnDetails);
        } else {
            transactionService.saveTransaction(txnDetails);
        }
        return "redirect:/";
    }

    @PostMapping("/transactions/delete/{id}")
    public String deleteTransaction(@PathVariable("id") Long id) {
        if (id != null) {
            transactionService.deleteTransaction(id);
        }
        return "redirect:/";
    }
}
