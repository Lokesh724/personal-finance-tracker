package com.finance.personal_finance_tracker.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.MediaType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

@SpringBootTest
@AutoConfigureMockMvc
public class TransactionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void testAddTransaction() throws Exception {
        String json = """
            {
              "amount": 500,
              "description": "Food",
              "category": "Expense",
              "date": "2025-01-01"
            }
            """;

        mockMvc.perform(MockMvcRequestBuilders.post("/api/transactions")
                        .contentType(String.valueOf(MediaType.APPLICATION_JSON))
                        .content(json))
                .andExpect(MockMvcResultMatchers.status().isOk());
    }

    @Test
    public void testGetAllTransactions() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/api/transactions"))
                .andExpect(MockMvcResultMatchers.status().isOk());
    }
}
