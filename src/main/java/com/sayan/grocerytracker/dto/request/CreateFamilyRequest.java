package com.sayan.grocerytracker.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreateFamilyRequest {

    @NotBlank
    private String name;
}
