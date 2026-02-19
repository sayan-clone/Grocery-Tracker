package com.sayan.grocerytracker.controller;

import com.sayan.grocerytracker.dto.request.CreateUserRequest;
import com.sayan.grocerytracker.dto.response.UserResponse;
import com.sayan.grocerytracker.service.UserService;

import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    public ResponseEntity<UserResponse> createUser(
            @RequestBody CreateUserRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(userService.createUser(request));
    }

    @GetMapping("/family/{familyId}")
    public ResponseEntity<List<UserResponse>> getUsersByFamily(
            @PathVariable Long familyId) {

        return ResponseEntity.ok(userService.getUsersByFamily(familyId));
    }
}

