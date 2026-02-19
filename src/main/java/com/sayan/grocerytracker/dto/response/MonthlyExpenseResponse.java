package com.sayan.grocerytracker.dto.response;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Map;

@Data
public class MonthlyExpenseResponse {

    private int month;
    private int year;

    private BigDecimal totalAmount;

    // userId -> amount
    private Map<Long, BigDecimal> memberWiseExpense;
}
