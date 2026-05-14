package com.expense.tracker.service;

import com.expense.tracker.dto.DashboardSummaryDTO;
import com.expense.tracker.model.Transaction;

import java.util.List;

public interface TransactionService {
    List<Transaction> getAllTransactions();
    Transaction getTransactionById(Long id);
    Transaction saveTransaction(Transaction transaction);
    Transaction updateTransaction(Long id, Transaction transactionDetails);
    void deleteTransaction(Long id);
    DashboardSummaryDTO getDashboardSummary();
}
