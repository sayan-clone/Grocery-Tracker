package com.sayan.grocerytracker.service;

import com.sayan.grocerytracker.dto.request.CreateGroceryListRequest;
import com.sayan.grocerytracker.dto.response.GroceryListResponse;

public interface GroceryListService {

    GroceryListResponse createMonthlyList(CreateGroceryListRequest request);

    GroceryListResponse getCurrentMonthList(Long familyId);
}
