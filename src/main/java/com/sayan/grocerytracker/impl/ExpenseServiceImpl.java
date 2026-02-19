package com.sayan.grocerytracker.impl;

import com.sayan.grocerytracker.dto.request.*;
import com.sayan.grocerytracker.dto.response.*;
import com.sayan.grocerytracker.entity.*;
import com.sayan.grocerytracker.exception.ResourceNotFoundException;
import com.sayan.grocerytracker.repository.ExpenseRepository;
import com.sayan.grocerytracker.repository.GroceryItemRepository;
import com.sayan.grocerytracker.repository.UserRepository;
import com.sayan.grocerytracker.service.ExpenseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ExpenseServiceImpl implements ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final GroceryItemRepository groceryItemRepository;
    private final UserRepository userRepository;

    @Override
    public ExpenseResponse addExpense(CreateExpenseRequest request) {

        GroceryItem item = groceryItemRepository.findById(request.getGroceryItemId())
                .orElseThrow(() -> new ResourceNotFoundException("Item not found"));

        AppUser user = userRepository.findById(request.getPaidBy())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Expense expense = new Expense();
        expense.setGroceryItem(item);
        expense.setPaidBy(user);
        expense.setAmount(request.getAmount());
        expense.setPurchaseDate(request.getPurchaseDate());

        Expense saved = expenseRepository.save(expense);
        return mapToResponse(saved);
    }

    @Override
    public MonthlyExpenseResponse getMonthlyExpense(Long familyId, int month, int year) {

        List<Expense> expenses =
                expenseRepository.findMonthlyExpenses(familyId, month, year);

        BigDecimal totalAmount = BigDecimal.ZERO;
        Map<Long, BigDecimal> memberWiseExpense = new HashMap<>();

        for (Expense expense : expenses) {
            BigDecimal amount = expense.getAmount();
            Long userId = expense.getPaidBy().getId();

            totalAmount = totalAmount.add(amount);

            memberWiseExpense.merge(
                    userId,
                    amount,
                    BigDecimal::add
            );
        }

        MonthlyExpenseResponse response = new MonthlyExpenseResponse();
        response.setMonth(month);
        response.setYear(year);
        response.setTotalAmount(totalAmount);
        response.setMemberWiseExpense(memberWiseExpense);

        return response;
    }

    private ExpenseResponse mapToResponse(Expense expense) {
        ExpenseResponse response = new ExpenseResponse();
        response.setId(expense.getId());
        response.setGroceryItemId(expense.getGroceryItem().getId());
        response.setPaidBy(expense.getPaidBy().getId());
        response.setAmount(expense.getAmount());
        response.setPurchaseDate(expense.getPurchaseDate());
        return response;
    }

}
