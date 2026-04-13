package com.codewithJeff.UserManagementSystem.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserUpdateRequest {

    @NotNull
    private UUID uuid;

    @NotNull
    private String firstName;


    private String middleName;

    @NotNull
    private String lastName;

    @Email
    @NotNull
    private String email;

    private String phoneNumber;

    @NotNull
    @Positive
    private int age;

}
