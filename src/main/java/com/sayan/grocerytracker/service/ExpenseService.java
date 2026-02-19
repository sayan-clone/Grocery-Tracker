package com.sayan.grocerytracker.service;

import com.sayan.grocerytracker.dto.request.CreateExpenseRequest;
import com.sayan.grocerytracker.dto.response.ExpenseResponse;
import com.sayan.grocerytracker.dto.response.MonthlyExpenseResponse;

public interface ExpenseService {

    ExpenseResponse addExpense(CreateExpenseRequest request);

    MonthlyExpenseResponse getMonthlyExpense(Long familyId, int month, int year);
}
