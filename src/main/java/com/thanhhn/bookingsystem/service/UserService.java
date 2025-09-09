package com.thanhhn.bookingsystem.service;

import com.thanhhn.bookingsystem.dto.UserRequest;
import com.thanhhn.bookingsystem.dto.UserResponse;

import java.util.List;

public interface UserService {
    List<UserResponse> getAllUsers();

    UserResponse getUserById(Long id);

    UserResponse getUserByUsername(String username);

    UserResponse createUser(UserRequest userRequest);

    UserResponse updateUser(Long id, UserRequest userRequest);

    void deleteUser(Long id);
}
