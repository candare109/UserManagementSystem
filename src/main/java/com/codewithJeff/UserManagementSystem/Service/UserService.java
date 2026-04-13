package com.codewithJeff.UserManagementSystem.Service;


import com.codewithJeff.UserManagementSystem.dto.UserRequest;
import com.codewithJeff.UserManagementSystem.dto.UserResponse;

public interface UserService {

    UserResponse createUser(UserRequest userRequest);
}
