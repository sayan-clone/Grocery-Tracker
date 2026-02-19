package com.sayan.grocerytracker.controller;

import com.sayan.grocerytracker.dto.response.*;
import com.sayan.grocerytracker.dto.request.*;
import com.sayan.grocerytracker.service.GroceryItemService;

import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/grocery-items")
@RequiredArgsConstructor
public class GroceryItemController {

    private final GroceryItemService groceryItemService;

    @PostMapping
    public ResponseEntity<GroceryItemResponse> addItem(
            @RequestBody CreateGroceryItemRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(groceryItemService.addItem(request));
    }

    @PatchMapping("/{itemId}/status")
    public ResponseEntity<GroceryItemResponse> updateStatus(
            @PathVariable Long itemId,
            @RequestParam String status) {

        return ResponseEntity.ok(
                groceryItemService.updateStatus(itemId, status)
        );
    }

    @GetMapping("/list/{listId}")
    public ResponseEntity<List<GroceryItemResponse>> getItemsByList(
            @PathVariable Long listId) {

        return ResponseEntity.ok(
                groceryItemService.getItemsByList(listId)
        );
    }
}

