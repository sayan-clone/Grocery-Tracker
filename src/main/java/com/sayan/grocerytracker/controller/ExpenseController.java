package com.sayan.grocerytracker.controller;

import com.sayan.grocerytracker.dto.request.CreateExpenseRequest;
import com.sayan.grocerytracker.dto.response.ExpenseResponse;
import com.sayan.grocerytracker.dto.response.MonthlyExpenseResponse;
import com.sayan.grocerytracker.service.ExpenseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/expenses")
@RequiredArgsConstructor
public class ExpenseController {

    private final ExpenseService expenseService;

    @PostMapping
    public ResponseEntity<ExpenseResponse> addExpense(
            @RequestBody CreateExpenseRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(expenseService.addExpense(request));
    }

    @GetMapping("/family/{familyId}/monthly")
    public ResponseEntity<MonthlyExpenseResponse> getMonthlyExpense(
            @PathVariable Long familyId,
            @RequestParam int month,
            @RequestParam int year) {

        return ResponseEntity.ok(
                expenseService.getMonthlyExpense(familyId, month, year)
        );
    }
}

