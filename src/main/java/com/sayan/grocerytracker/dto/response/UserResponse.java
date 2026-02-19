package com.sayan.grocerytracker.dto.response;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserResponse {

    private Long id;
    private Long familyId;
    private String name;
    private String email;
    private String role;
    private LocalDateTime createdAt;
}
