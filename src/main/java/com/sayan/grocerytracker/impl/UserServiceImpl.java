package com.sayan.grocerytracker.impl;

import com.sayan.grocerytracker.dto.request.CreateUserRequest;
import com.sayan.grocerytracker.dto.response.UserResponse;
import com.sayan.grocerytracker.entity.AppUser;
import com.sayan.grocerytracker.entity.Family;
import com.sayan.grocerytracker.exception.ResourceNotFoundException;
import com.sayan.grocerytracker.repository.UserRepository;
import com.sayan.grocerytracker.repository.FamilyRepository;
import com.sayan.grocerytracker.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final FamilyRepository familyRepository;

    @Override
    public UserResponse createUser(CreateUserRequest request) {
        Family family = familyRepository.findById(request.getFamilyId())
                .orElseThrow(() -> new ResourceNotFoundException("Family not found"));

        AppUser user = new AppUser();
        user.setFamily(family);
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setRole(request.getRole());

        return mapToResponse(userRepository.save(user));
    }

    @Override
    public List<UserResponse> getUsersByFamily(Long familyId) {
        return userRepository.findByFamilyId(familyId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private UserResponse mapToResponse(AppUser user) {
        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setFamilyId(user.getFamily().getId());
        response.setName(user.getName());
        response.setEmail(user.getEmail());
        response.setRole(user.getRole());
        response.setCreatedAt(user.getCreatedAt());
        return response;
    }
}
