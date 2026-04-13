package com.codewithJeff.UserManagementSystem.dto;

import jakarta.validation.constraints.*;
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


    @NotBlank
    private String firstName;


    private String middleName;

    @NotBlank
    private String lastName;

    @Email
    @NotNull
    private String email;

    @NotBlank
    @Pattern(regexp = "^\\+?[0-9\\-\\s]{7,20}$", message = "Invalid phone number format")
    private String phoneNumber;

    @NotNull
    @Positive
    private Integer age;

}
