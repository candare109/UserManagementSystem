package com.codewithJeff.UserManagementSystem.Controller;

import com.codewithJeff.UserManagementSystem.Service.UserService;
import com.codewithJeff.UserManagementSystem.dto.UserRequest;
import com.codewithJeff.UserManagementSystem.dto.UserResponse;
import com.codewithJeff.UserManagementSystem.dto.UserUpdateRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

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

    @GetMapping("{uuid}")
    @ResponseStatus(HttpStatus.OK)
    public UserResponse getUserByUuid(@PathVariable UUID uuid){
        return userService.getUserByUuid(uuid);
    }

    @PutMapping("{uuid}")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public UserResponse updateUser(@PathVariable UUID uuid, @Valid @RequestBody UserUpdateRequest userUpdateRequest){
        return userService.updateUser(uuid, userUpdateRequest);
    }

    @DeleteMapping("{uuid}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteUser(@PathVariable UUID uuid){
        userService.deleteUser(uuid);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<UserResponse> getAllUsers(){
        return userService.getAllUsers();
    }

}
