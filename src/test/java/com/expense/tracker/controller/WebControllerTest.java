package com.expense.tracker.controller;

import com.expense.tracker.dto.DashboardSummaryDTO;
import com.expense.tracker.model.Transaction;
import com.expense.tracker.service.TransactionService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.ArrayList;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(WebController.class)
public class WebControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private TransactionService transactionService;

    @BeforeEach
    public void setup() {
        DashboardSummaryDTO summaryDTO = new DashboardSummaryDTO();
        summaryDTO.setTotalIncome(500.0);
        summaryDTO.setTotalExpense(100.0);
        summaryDTO.setTotalBalance(400.0);

        when(transactionService.getDashboardSummary()).thenReturn(summaryDTO);
        when(transactionService.getAllTransactions()).thenReturn(new ArrayList<>());
    }

    @Test
    public void testIndexPage() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("index"))
                .andExpect(model().attributeExists("transactions"))
                .andExpect(model().attributeExists("totalIncome"))
                .andExpect(model().attributeExists("totalExpense"))
                .andExpect(model().attributeExists("totalBalance"));
    }

    @Test
    public void testSaveNewTransaction() throws Exception {
        mockMvc.perform(post("/transactions/save")
                .param("title", "Test Title")
                .param("amount", "100.0")
                .param("type", "expense"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"));

        verify(transactionService, times(1)).saveTransaction(any(Transaction.class));
    }

    @Test
    public void testUpdateExistingTransaction() throws Exception {
        mockMvc.perform(post("/transactions/save")
                .param("id", "1")
                .param("title", "Updated Title")
                .param("amount", "150.0")
                .param("type", "income"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"));

        verify(transactionService, times(1)).updateTransaction(eq(1L), any(Transaction.class));
    }

    @Test
    public void testDeleteTransaction() throws Exception {
        mockMvc.perform(post("/transactions/delete/1"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"));

        verify(transactionService, times(1)).deleteTransaction(1L);
    }
}
