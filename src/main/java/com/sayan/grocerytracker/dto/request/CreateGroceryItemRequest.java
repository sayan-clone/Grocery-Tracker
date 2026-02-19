package com.sayan.grocerytracker.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateGroceryItemRequest {

    @NotNull
    private Long groceryListId;

    @NotBlank
    private String name;

    private String quantity;

    private String category;

    @NotNull
    private Long addedBy;
}
