package com.sayan.grocerytracker.service;

import com.sayan.grocerytracker.dto.request.CreateGroceryItemRequest;
import com.sayan.grocerytracker.dto.response.GroceryItemResponse;

import java.util.List;

public interface GroceryItemService {

    GroceryItemResponse addItem(CreateGroceryItemRequest request);

    GroceryItemResponse updateStatus(Long itemId, String status);

    List<GroceryItemResponse> getItemsByList(Long listId);
}
