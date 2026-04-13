package com.codewithJeff.UserManagementSystem.Controller;

import com.codewithJeff.UserManagementSystem.Service.UserService;
import com.codewithJeff.UserManagementSystem.dto.UserRequest;
import com.codewithJeff.UserManagementSystem.dto.UserResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api-v1/user-management")
@RequiredArgsConstructor
public class UserManagementController {

    private final UserService userService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse createUser(@Valid @RequestBody UserRequest userRequest){
        return userService.createUser(userRequest);
    };

}
