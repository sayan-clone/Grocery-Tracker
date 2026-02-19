package com.sayan.grocerytracker.controller;

import com.sayan.grocerytracker.dto.request.CreateFamilyRequest;
import com.sayan.grocerytracker.dto.response.FamilyResponse;
import com.sayan.grocerytracker.service.FamilyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/families")
@RequiredArgsConstructor
public class FamilyController {

    private final FamilyService familyService;

    @PostMapping
    public ResponseEntity<FamilyResponse> createFamily(
            @RequestBody CreateFamilyRequest request) {

        FamilyResponse response = familyService.createFamily(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{familyId}")
    public ResponseEntity<FamilyResponse> getFamily(
            @PathVariable Long familyId) {

        return ResponseEntity.ok(familyService.getFamilyById(familyId));
    }
}

