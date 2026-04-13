package com.codewithJeff.UserManagementSystem.Implementation;

import com.codewithJeff.UserManagementSystem.Entity.Users;
import com.codewithJeff.UserManagementSystem.Exception.ResourceAlreadyExist;
import com.codewithJeff.UserManagementSystem.Repository.UsersRepository;
import com.codewithJeff.UserManagementSystem.Service.UserService;
import com.codewithJeff.UserManagementSystem.dto.UserRequest;
import com.codewithJeff.UserManagementSystem.dto.UserResponse;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;


@Service
@Slf4j
@AllArgsConstructor
public class UserImplementation implements UserService {

    private final UsersRepository usersRepository;

    @Override
    public UserResponse createUser(UserRequest userRequest){
        usersRepository.findByEmail(userRequest.getEmail())
                .ifPresent(u -> { throw new ResourceAlreadyExist("Email already exists"); });

        Users newUser = Users.builder()
                .firstName(userRequest.getFirstName())
                .middleName(userRequest.getMiddleName())
                .lastName(userRequest.getLastName())
                .email(userRequest.getEmail())
                .phoneNumber(String.valueOf(userRequest.getPhoneNumber()))
                .age(userRequest.getAge())
                .build();
        Users savedUser = usersRepository.save(newUser);


        return UserResponse.builder()
                .uuid(savedUser.getUuid())
                .name(savedUser.getFirstName() + " " + savedUser.getMiddleName() + " " + savedUser.getLastName())
                .email(savedUser.getEmail())
                .phoneNumber(savedUser.getPhoneNumber())
                .age(savedUser.getAge())
                .build();

    }
}
