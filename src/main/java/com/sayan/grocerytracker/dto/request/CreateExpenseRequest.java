package com.sayan.grocerytracker.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class CreateExpenseRequest {

    @NotNull
    private Long groceryItemId;

    @NotNull
    private Long paidBy;

    @Positive
    private BigDecimal amount;

    @NotNull
    private LocalDate purchaseDate;
}
