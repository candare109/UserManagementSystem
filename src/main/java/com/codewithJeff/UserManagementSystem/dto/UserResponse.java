package com.codewithJeff.UserManagementSystem.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserResponse {

    private UUID uuid;
    private String name;
    private String email;
    private String phoneNumber;
    private Integer age;


}
