package com.codewithJeff.UserManagementSystem.Implementation;

import com.codewithJeff.UserManagementSystem.Entity.Users;
import com.codewithJeff.UserManagementSystem.Exception.ResourceAlreadyExist;
import com.codewithJeff.UserManagementSystem.Exception.ResourceNotFound;
import com.codewithJeff.UserManagementSystem.Repository.UsersRepository;
import com.codewithJeff.UserManagementSystem.Service.UserService;
import com.codewithJeff.UserManagementSystem.dto.UserRequest;
import com.codewithJeff.UserManagementSystem.dto.UserResponse;
import com.codewithJeff.UserManagementSystem.dto.UserUpdateRequest;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;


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

    @Override
    public UserResponse getUserByUuid(UUID uuid){
       Users user = usersRepository.findUsersByUuid(uuid)
                .orElseThrow(() -> new ResourceNotFound("User with uuid " + uuid + "not found"));

     return UserResponse.builder()
              .uuid(uuid)
              .name(user.getFirstName() + " " + user.getMiddleName() + " " + user.getLastName())
              .email(user.getEmail())
              .phoneNumber(user.getPhoneNumber())
              .age(user.getAge())
              .build();
    }

    @Override
    public UserResponse updateUser(UUID uuid, UserUpdateRequest userUpdateRequest){
        Users users = usersRepository.findUsersByUuid(uuid)
                .orElseThrow(() -> new ResourceNotFound("User with uuid " + uuid + "not found"));

        users.setFirstName(userUpdateRequest.getFirstName());
        users.setMiddleName(userUpdateRequest.getMiddleName());
        users.setLastName(userUpdateRequest.getLastName());
        users.setEmail(userUpdateRequest.getEmail());
        users.setPhoneNumber(userUpdateRequest.getPhoneNumber());
        users.setAge(userUpdateRequest.getAge());

        Users savedUser = usersRepository.save(users);

        return UserResponse.builder()
                .uuid(savedUser.getUuid())
                .name(savedUser.getFirstName() +" "+savedUser.getLastName())
                .email(savedUser.getEmail())
                .phoneNumber(savedUser.getPhoneNumber())
                .age(savedUser.getAge())
                .build();
    }

    @Override
    public void deleteUser(UUID uuid){
        Users users = usersRepository.findUsersByUuid(uuid)
                .orElseThrow(() -> new ResourceNotFound("User with uuid " + uuid + "not found"));
        usersRepository.delete(users);
    }


    @Override
    public List<UserResponse> getAllUsers(){
        return usersRepository.findAll()
                .stream().map(this::response).toList();
    }
    private UserResponse response(Users user){

        return UserResponse.builder()
                .uuid(user.getUuid())
                .name(user.getFirstName()+" "+user.getMiddleName()+" "+user.getLastName())
                .email(user.getEmail())
                .phoneNumber(user.getPhoneNumber())
                .age(user.getAge())
                .build();
    }

}
