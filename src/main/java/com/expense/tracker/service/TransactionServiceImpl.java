package com.expense.tracker.service;

import com.expense.tracker.dto.DashboardSummaryDTO;
import com.expense.tracker.exception.ResourceNotFoundException;
import com.expense.tracker.model.Transaction;
import com.expense.tracker.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class TransactionServiceImpl implements TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    @Override
    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll(Sort.by(Sort.Direction.DESC, "date"));
    }

    @Override
    public Transaction getTransactionById(Long id) {
        return transactionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Transaction not found for this id :: " + id));
    }

    @Override
    public Transaction saveTransaction(Transaction transaction) {
        return transactionRepository.save(transaction);
    }

    @Override
    public Transaction updateTransaction(Long id, Transaction transactionDetails) {
        Transaction existingTxn = getTransactionById(id);
        existingTxn.setType(transactionDetails.getType());
        existingTxn.setTitle(transactionDetails.getTitle());
        existingTxn.setAmount(transactionDetails.getAmount());
        existingTxn.setDate(transactionDetails.getDate());
        existingTxn.setCategory(transactionDetails.getCategory());
        return transactionRepository.save(existingTxn);
    }

    @Override
    public void deleteTransaction(Long id) {
        Transaction existingTxn = getTransactionById(id);
        transactionRepository.delete(existingTxn);
    }

    @Override
    public DashboardSummaryDTO getDashboardSummary() {
        List<Transaction> transactions = getAllTransactions();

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

        double totalBalance = totalIncome - totalExpense;
        return new DashboardSummaryDTO(totalIncome, totalExpense, totalBalance, expenseByCategory);
    }
}
