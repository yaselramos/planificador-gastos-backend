package com.control_gastos.control_gastos.controller;

import com.control_gastos.control_gastos.service.ExpenseService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ExpenseController.class)
class ExpenseControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ExpenseService expenseService;

    @Test
    void saveExpensesReturnsOkWhenPayloadIsValid() throws Exception {
        String body = """
                {
                  "expenses": [
                    {
                      "id": "tmp-1",
                      "amount": 120.50,
                      "description": "Supermercado",
                      "category": "1",
                      "date": "2026-04-06T12:00:00Z"
                    }
                  ]
                }
                """;

        mockMvc.perform(post("/api/budgets/{budgetId}/expenses", 10L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isOk());

        verify(expenseService).saveAll(eq(10L), anyList());
    }

    @Test
    void saveExpensesReturnsUnprocessableEntityWhenServiceFails() throws Exception {
        String body = """
                {
                  "expenses": [
                    {
                      "id": "tmp-1",
                      "amount": 120.50,
                      "description": "Supermercado",
                      "category": "1",
                      "date": "2026-04-06T12:00:00Z"
                    }
                  ]
                }
                """;

        doThrow(new IllegalArgumentException("invalid category"))
                .when(expenseService)
                .saveAll(eq(10L), anyList());

        mockMvc.perform(post("/api/budgets/{budgetId}/expenses", 10L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isUnprocessableEntity())
                .andExpect(jsonPath("$.error").value("UNPROCESSABLE_ENTITY"))
                .andExpect(jsonPath("$.message").value("invalid category"));
    }

    @Test
    void saveExpensesReturnsBadRequestWhenValidationFails() throws Exception {
        String body = """
                {
                  "expenses": [
                    {
                      "id": "tmp-1",
                      "amount": null,
                      "description": "",
                      "category": "abc",
                      "date": ""
                    }
                  ]
                }
                """;

        mockMvc.perform(post("/api/budgets/{budgetId}/expenses", 10L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("BAD_REQUEST"))
                .andExpect(jsonPath("$.fieldErrors['expenses[0].amount']").exists())
                .andExpect(jsonPath("$.fieldErrors['expenses[0].description']").exists())
                .andExpect(jsonPath("$.fieldErrors['expenses[0].category']").exists())
                .andExpect(jsonPath("$.fieldErrors['expenses[0].date']").exists());
    }
}
