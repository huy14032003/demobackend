package com.example.demo.user.service;

import com.example.demo.user.dto.CreateUserRequest;
import com.example.demo.user.dto.UserDTO;
import java.util.List;

public interface UserService {
    UserDTO createUser(CreateUserRequest request);

    List<UserDTO> getAllUsers();

    UserDTO getUserById(Long id);

    UserDTO removeUser(Long id);
}
