package com.expense.tracker.controller;

import com.expense.tracker.model.Transaction;
import com.expense.tracker.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Sort;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    @Autowired
    private TransactionRepository transactionRepository;

    @GetMapping
    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll(Sort.by(Sort.Direction.DESC, "date"));
    }

    @PostMapping
    public Transaction createTransaction(@RequestBody Transaction transaction) {
        return transactionRepository.save(transaction);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Transaction> updateTransaction(@PathVariable Long id, @RequestBody Transaction txnDetails) {
        Transaction txn = transactionRepository.findById(id).orElseThrow();
        txn.setType(txnDetails.getType());
        txn.setTitle(txnDetails.getTitle());
        txn.setAmount(txnDetails.getAmount());
        txn.setDate(txnDetails.getDate());
        txn.setCategory(txnDetails.getCategory());
        return ResponseEntity.ok(transactionRepository.save(txn));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTransaction(@PathVariable Long id) {
        transactionRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }
}
