package com.sayan.grocerytracker.impl;

import com.sayan.grocerytracker.dto.request.CreateFamilyRequest;
import com.sayan.grocerytracker.dto.response.FamilyResponse;
import com.sayan.grocerytracker.entity.Family;
import com.sayan.grocerytracker.exception.ResourceNotFoundException;
import com.sayan.grocerytracker.repository.FamilyRepository;
import com.sayan.grocerytracker.service.FamilyService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FamilyServiceImpl implements FamilyService {

    private final FamilyRepository familyRepository;

    @Override
    public FamilyResponse createFamily(CreateFamilyRequest request) {
        Family family = new Family();
        family.setName(request.getName());

        Family saved = familyRepository.save(family);

        return mapToResponse(saved);
    }

    @Override
    public FamilyResponse getFamilyById(Long familyId) {
        Family family = familyRepository.findById(familyId)
                .orElseThrow(() -> new ResourceNotFoundException("Family not found"));

        return mapToResponse(family);
    }

    private FamilyResponse mapToResponse(Family family) {
        FamilyResponse response = new FamilyResponse();
        response.setId(family.getId());
        response.setName(family.getName());
        response.setCreatedAt(family.getCreatedAt());
        return response;
    }
}
