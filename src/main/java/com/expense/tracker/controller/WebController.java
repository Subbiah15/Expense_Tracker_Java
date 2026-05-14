package com.expense.tracker.controller;

import com.expense.tracker.model.Transaction;
import com.expense.tracker.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class WebController {

    @Autowired
    private TransactionRepository transactionRepository;

    @GetMapping("/")
    public String index(Model model) {
        List<Transaction> transactions = transactionRepository.findAll(Sort.by(Sort.Direction.DESC, "date"));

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

        model.addAttribute("transactions", transactions);
        model.addAttribute("totalIncome", totalIncome);
        model.addAttribute("totalExpense", totalExpense);
        model.addAttribute("totalBalance", totalIncome - totalExpense);

        try {
            ObjectMapper mapper = new ObjectMapper();
            model.addAttribute("expenseByCategoryJson", mapper.writeValueAsString(expenseByCategory));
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
            Transaction existingTxn = transactionRepository.findById(txnId).orElse(null);
            if (existingTxn != null) {
                existingTxn.setType(txnDetails.getType());
                existingTxn.setTitle(txnDetails.getTitle());
                existingTxn.setAmount(txnDetails.getAmount());
                existingTxn.setDate(txnDetails.getDate());
                existingTxn.setCategory(txnDetails.getCategory());
                transactionRepository.save(existingTxn);
            }
        } else {
            transactionRepository.save(txnDetails);
        }
        return "redirect:/";
    }

    @PostMapping("/transactions/delete/{id}")
    public String deleteTransaction(@PathVariable("id") Long id) {
        if (id != null && transactionRepository.existsById(id)) {
            transactionRepository.deleteById(id);
        }
        return "redirect:/";
    }
}
