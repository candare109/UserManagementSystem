package com.codewithJeff.UserManagementSystem.Service;


import com.codewithJeff.UserManagementSystem.dto.UserRequest;
import com.codewithJeff.UserManagementSystem.dto.UserResponse;
import com.codewithJeff.UserManagementSystem.dto.UserUpdateRequest;

import java.util.List;
import java.util.UUID;

public interface UserService {

    UserResponse createUser(UserRequest userRequest);

    UserResponse getUserByUuid(UUID uuid);

    UserResponse updateUser(UUID uuid, UserUpdateRequest userUpdateRequest);

    void deleteUser(UUID uuid);

    List<UserResponse> getAllUsers();
}
