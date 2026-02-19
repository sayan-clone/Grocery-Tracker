package com.sayan.grocerytracker.service;

import com.sayan.grocerytracker.dto.request.CreateUserRequest;
import com.sayan.grocerytracker.dto.response.UserResponse;

import java.util.List;

public interface UserService {

    UserResponse createUser(CreateUserRequest request);

    List<UserResponse> getUsersByFamily(Long familyId);
}
