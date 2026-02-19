package com.sayan.grocerytracker.impl;

import com.sayan.grocerytracker.dto.request.*;
import com.sayan.grocerytracker.dto.response.*;
import com.sayan.grocerytracker.entity.*;
import com.sayan.grocerytracker.service.*;
import com.sayan.grocerytracker.exception.ResourceNotFoundException;
import com.sayan.grocerytracker.repository.*;

import com.sayan.grocerytracker.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GroceryItemServiceImpl implements GroceryItemService {

    private final GroceryItemRepository groceryItemRepository;
    private final GroceryListRepository groceryListRepository;
    private final UserRepository userRepository;

    @Override
    public GroceryItemResponse addItem(CreateGroceryItemRequest request) {

        GroceryList list = groceryListRepository.findById(request.getGroceryListId())
                .orElseThrow(() -> new ResourceNotFoundException("List not found"));

        AppUser user = userRepository.findById(request.getAddedBy())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        GroceryItem item = new GroceryItem();
        item.setGroceryList(list);
        item.setName(request.getName());
        item.setQuantity(request.getQuantity());
        item.setCategory(request.getCategory());
        item.setStatus("TO_BUY");
        item.setAddedBy(user);

        GroceryItem saved = groceryItemRepository.save(item);
        return mapToResponse(saved);
    }

    @Override
    public GroceryItemResponse updateStatus(Long itemId, String status) {
        GroceryItem item = groceryItemRepository.findById(itemId)
                .orElseThrow(() -> new ResourceNotFoundException("Item not found"));

        item.setStatus(status);
        return mapToResponse(groceryItemRepository.save(item));
    }

    @Override
    public List<GroceryItemResponse> getItemsByList(Long listId) {
        return groceryItemRepository.findByGroceryListId(listId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private GroceryItemResponse mapToResponse(GroceryItem item) {
        GroceryItemResponse response = new GroceryItemResponse();
        response.setId(item.getId());
        response.setGroceryListId(item.getGroceryList().getId());
        response.setName(item.getName());
        response.setQuantity(item.getQuantity());
        response.setCategory(item.getCategory());
        response.setStatus(item.getStatus());
        response.setAddedBy(item.getAddedBy().getId());
        response.setAddedAt(item.getAddedAt());
        return response;
    }

}
