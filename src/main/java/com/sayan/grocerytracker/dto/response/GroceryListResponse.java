package com.sayan.grocerytracker.dto.response;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class GroceryListResponse {

    private Long id;
    private Long familyId;
    private int month;
    private int year;
    private LocalDateTime createdAt;
}
