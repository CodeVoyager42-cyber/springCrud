package com.example.crudapplication.service.impl;

import com.example.crudapplication.dto.UserDTO;
import com.example.crudapplication.entity.User;
import com.example.crudapplication.exception.ResourceNotFoundException;
import com.example.crudapplication.exception.EmailAlreadyExistsException;
import com.example.crudapplication.repository.UserRepository;
import com.example.crudapplication.service.UserService;
import com.example.crudapplication.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j                           // Adds a log field for logging
@Service
@RequiredArgsConstructor         // Generates constructor for final fields (userRepository, userMapper)
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    private void checkIfEmailExists(String email) {
        if (userRepository.existsByEmail(email)) {
            log.warn("Attempt to create/update user with existing email: {}", email);
            throw new EmailAlreadyExistsException("This email is already been used ");
        }
    }

    @Override
    public UserDTO createUser(UserDTO dto) {
        log.info("Creating new user with email: {}", dto.getEmail());
        checkIfEmailExists(dto.getEmail());
        User user = userMapper.toEntity(dto);
        User savedUser = userRepository.save(user);
        log.debug("User created with id: {}", savedUser.getId());
        return userMapper.toDTO(savedUser);
    }

    @Override
    public UserDTO updateUser(Long id, UserDTO dto) {
        log.info("Updating user with id: {}", id);
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if (!user.getEmail().equals(dto.getEmail())) {
            checkIfEmailExists(dto.getEmail());
        }

        user.setName(dto.getName());
        user.setEmail(dto.getEmail());

        User updatedUser = userRepository.save(user);
        return userMapper.toDTO(updatedUser);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserDTO> getAllUsers() {
        log.debug("Fetching all users");
        List<User> users = userRepository.findAll();
        return users.stream()
                .map(userMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public UserDTO getUserById(Long id) {
        log.debug("Fetching user by id: {}", id);
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id " + id));
        return userMapper.toDTO(user);
    }

    @Override
    public void deleteUser(Long id) {
        log.info("Deleting user with id: {}", id);
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id " + id));
        userRepository.delete(user);
        log.debug("User deleted successfully");
    }
}