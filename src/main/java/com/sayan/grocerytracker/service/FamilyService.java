package com.sayan.grocerytracker.service;

import com.sayan.grocerytracker.dto.request.CreateFamilyRequest;
import com.sayan.grocerytracker.dto.response.FamilyResponse;

public interface FamilyService {

    FamilyResponse createFamily(CreateFamilyRequest request);

    FamilyResponse getFamilyById(Long familyId);
}
