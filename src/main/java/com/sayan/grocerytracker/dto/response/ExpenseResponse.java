package com.sayan.grocerytracker.dto.response;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class ExpenseResponse {

    private Long id;
    private Long groceryItemId;
    private Long paidBy;
    private BigDecimal amount;
    private LocalDate purchaseDate;
}
