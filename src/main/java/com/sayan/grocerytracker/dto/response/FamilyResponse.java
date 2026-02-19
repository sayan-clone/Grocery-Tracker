package com.sayan.grocerytracker.dto.response;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class FamilyResponse {

    private Long id;
    private String name;
    private LocalDateTime createdAt;
}
