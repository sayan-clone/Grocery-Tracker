package com.sayan.grocerytracker.impl;

import com.sayan.grocerytracker.dto.request.CreateGroceryListRequest;
import com.sayan.grocerytracker.dto.response.GroceryListResponse;
import com.sayan.grocerytracker.entity.Family;
import com.sayan.grocerytracker.entity.GroceryList;
import com.sayan.grocerytracker.exception.ResourceNotFoundException;
import com.sayan.grocerytracker.repository.FamilyRepository;
import com.sayan.grocerytracker.repository.GroceryListRepository;
import com.sayan.grocerytracker.service.GroceryListService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class GroceryListServiceImpl implements GroceryListService {

    private final GroceryListRepository groceryListRepository;
    private final FamilyRepository familyRepository;

    @Override
    public GroceryListResponse createMonthlyList(CreateGroceryListRequest request) {
        Family family = familyRepository.findById(request.getFamilyId())
                .orElseThrow(() -> new ResourceNotFoundException("Family not found"));

        GroceryList list = new GroceryList();
        list.setFamily(family);
        list.setMonth(request.getMonth());
        list.setYear(request.getYear());

        return mapToResponse(groceryListRepository.save(list));
    }

    @Override
    public GroceryListResponse getCurrentMonthList(Long familyId) {
        LocalDate now = LocalDate.now();

        GroceryList list = groceryListRepository
                .findByFamilyIdAndMonthAndYear(familyId, now.getMonthValue(), now.getYear())
                .orElseThrow(() -> new ResourceNotFoundException("Grocery list not found"));

        return mapToResponse(list);
    }

    private GroceryListResponse mapToResponse(GroceryList list) {
        GroceryListResponse response = new GroceryListResponse();
        response.setId(list.getId());
        response.setFamilyId(list.getFamily().getId());
        response.setMonth(list.getMonth());
        response.setYear(list.getYear());
        response.setCreatedAt(list.getCreatedAt());
        return response;
    }
}
