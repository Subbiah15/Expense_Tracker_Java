package com.expense.tracker.service;

import com.expense.tracker.dto.DashboardSummaryDTO;
import com.expense.tracker.exception.ResourceNotFoundException;
import com.expense.tracker.model.Transaction;
import com.expense.tracker.repository.TransactionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.domain.Sort;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class TransactionServiceTest {

    @Mock
    private TransactionRepository transactionRepository;

    @InjectMocks
    private TransactionServiceImpl transactionService;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testGetAllTransactions() {
        Transaction t1 = new Transaction();
        t1.setId(1L);
        t1.setTitle("Test 1");

        Transaction t2 = new Transaction();
        t2.setId(2L);
        t2.setTitle("Test 2");

        when(transactionRepository.findAll(any(Sort.class))).thenReturn(Arrays.asList(t1, t2));

        List<Transaction> result = transactionService.getAllTransactions();

        assertEquals(2, result.size());
        verify(transactionRepository, times(1)).findAll(any(Sort.class));
    }

    @Test
    public void testGetTransactionById() {
        Transaction t = new Transaction();
        t.setId(1L);
        t.setTitle("Test");

        when(transactionRepository.findById(1L)).thenReturn(Optional.of(t));

        Transaction result = transactionService.getTransactionById(1L);

        assertNotNull(result);
        assertEquals("Test", result.getTitle());
    }

    @Test
    public void testGetTransactionByIdNotFound() {
        when(transactionRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> transactionService.getTransactionById(1L));
    }

    @Test
    public void testSaveTransaction() {
        Transaction t = new Transaction();
        t.setTitle("New Transaction");

        when(transactionRepository.save(any(Transaction.class))).thenReturn(t);

        Transaction result = transactionService.saveTransaction(t);

        assertNotNull(result);
        assertEquals("New Transaction", result.getTitle());
        verify(transactionRepository, times(1)).save(t);
    }

    @Test
    public void testUpdateTransaction() {
        Transaction existing = new Transaction();
        existing.setId(1L);
        existing.setTitle("Old Title");

        Transaction updated = new Transaction();
        updated.setTitle("New Title");
        updated.setType("income");

        when(transactionRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(transactionRepository.save(any(Transaction.class))).thenReturn(existing);

        Transaction result = transactionService.updateTransaction(1L, updated);

        assertNotNull(result);
        assertEquals("New Title", existing.getTitle()); // Ensure reference was updated
        verify(transactionRepository, times(1)).save(existing);
    }

    @Test
    public void testDeleteTransaction() {
        Transaction t = new Transaction();
        t.setId(1L);

        when(transactionRepository.findById(1L)).thenReturn(Optional.of(t));
        doNothing().when(transactionRepository).delete(t);

        transactionService.deleteTransaction(1L);

        verify(transactionRepository, times(1)).delete(t);
    }

    @Test
    public void testGetDashboardSummary() {
        Transaction t1 = new Transaction();
        t1.setType("income");
        t1.setAmount(1000.0);

        Transaction t2 = new Transaction();
        t2.setType("expense");
        t2.setCategory("Food");
        t2.setAmount(200.0);

        when(transactionRepository.findAll(any(Sort.class))).thenReturn(Arrays.asList(t1, t2));

        DashboardSummaryDTO summary = transactionService.getDashboardSummary();

        assertEquals(1000.0, summary.getTotalIncome());
        assertEquals(200.0, summary.getTotalExpense());
        assertEquals(800.0, summary.getTotalBalance());
        assertEquals(200.0, summary.getExpenseByCategory().get("Food"));
    }
}
