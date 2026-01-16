package com.example.demo.user.service;

import com.example.demo.user.dto.CreateUserRequest;
import com.example.demo.user.dto.UserDTO;
import com.example.demo.user.entity.User;
import com.example.demo.user.exception.UserNotFoundException;
import com.example.demo.user.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDTO createUser(CreateUserRequest request) {
        User user = new User(request.getUserName(), request.getEmail());
        User savedUser = userRepository.save(user);
        return UserDTO.fromEntity(savedUser);
    }

    @Override
    public List<UserDTO> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(UserDTO::fromEntity)
                .toList();
    }

    @Override
    public UserDTO getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
        return UserDTO.fromEntity(user);
    }

    @Override
    public UserDTO removeUser(Long id) {
        User user= userRepository.findById((id)).orElseThrow(()-> new UserNotFoundException(id));
        userRepository.delete((user));
        return UserDTO.fromEntity(user);
    }
}
