package com.sayan.grocerytracker.controller;

import com.sayan.grocerytracker.dto.request.*;
import com.sayan.grocerytracker.dto.response.*;
import com.sayan.grocerytracker.service.GroceryListService;

import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/v1/grocery-lists")
@RequiredArgsConstructor
public class GroceryListController {

    private final GroceryListService groceryListService;

    @PostMapping
    public ResponseEntity<GroceryListResponse> createMonthlyList(
            @RequestBody CreateGroceryListRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(groceryListService.createMonthlyList(request));
    }

    @GetMapping("/family/{familyId}/current")
    public ResponseEntity<GroceryListResponse> getCurrentMonthList(
            @PathVariable Long familyId) {

        return ResponseEntity.ok(
                groceryListService.getCurrentMonthList(familyId)
        );
    }
}

