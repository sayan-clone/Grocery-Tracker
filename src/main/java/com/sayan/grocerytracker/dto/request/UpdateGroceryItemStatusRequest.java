package com.sayan.grocerytracker.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UpdateGroceryItemStatusRequest {

    @NotBlank
    private String status; // TO_BUY / BOUGHT
}
