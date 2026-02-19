package com.sayan.grocerytracker.dto.response;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class GroceryItemResponse {

    private Long id;
    private Long groceryListId;
    private String name;
    private String quantity;
    private String category;
    private String status;
    private Long addedBy;
    private LocalDateTime addedAt;
}
