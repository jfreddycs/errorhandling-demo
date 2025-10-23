package com.swift.errorhandlingdemo.service;

import com.swift.errorhandlingdemo.dto.UserRequest;
import com.swift.errorhandlingdemo.dto.UserResponse;
import com.swift.errorhandlingdemo.entity.User;
import com.swift.errorhandlingdemo.enums.ErrorCode;
import com.swift.errorhandlingdemo.exception.ResourceNotFoundException;
import com.swift.errorhandlingdemo.exception.ValidationException;
import com.swift.errorhandlingdemo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    @Transactional
    public UserResponse createUser(UserRequest userRequest) {
        log.info("Creating user with email: {}", userRequest.getEmail());

        validateUserRequest(userRequest);

        if (userRepository.existsByEmail(userRequest.getEmail())) {
            throw new ValidationException(ErrorCode.USER_ALREADY_EXISTS,
                    "User with email " + userRequest.getEmail() + " already exists");
        }

        try {
            User user = User.builder()
                    .name(userRequest.getName())
                    .email(userRequest.getEmail())
                    .balance(userRequest.getBalance())
                    .build();

            User savedUser = userRepository.save(user);
            log.info("User created successfully with ID: {}", savedUser.getId());

            return mapToUserResponse(savedUser);

        } catch (DataIntegrityViolationException e) {
            log.error("Data integrity violation while creating user", e);
            throw new ValidationException(ErrorCode.DATA_INTEGRITY_VIOLATION,
                    "Data integrity violation", e);
        }
    }

    @Transactional(readOnly = true)
    public UserResponse getUserById(Long id) {
        log.info("Fetching user with ID: {}", id);

        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(ErrorCode.USER_NOT_FOUND,
                        "User not found with ID: " + id));

        return mapToUserResponse(user);
    }

    @Transactional(readOnly = true)
    public List<UserResponse> getAllUsers() {
        log.info("Fetching all users");
        return userRepository.findAll()
                .stream()
                .map(this::mapToUserResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public UserResponse updateUserBalance(Long userId, BigDecimal amount) {
        log.info("Updating balance for user ID: {} with amount: {}", userId, amount);

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException(ErrorCode.USER_NOT_FOUND,
                        "User not found with ID: " + userId));

        if (user.getBalance().add(amount).compareTo(BigDecimal.ZERO) < 0) {
            throw new ValidationException(ErrorCode.INSUFFICIENT_BALANCE,
                    "Insufficient balance. Current balance: " + user.getBalance());
        }

        user.setBalance(user.getBalance().add(amount));
        User updatedUser = userRepository.save(user);

        log.info("Balance updated successfully for user ID: {}", userId);
        return mapToUserResponse(updatedUser);
    }

    @Transactional
    public void deleteUser(Long id) {
        log.info("Deleting user with ID: {}", id);

        if (!userRepository.existsById(id)) {
            throw new ResourceNotFoundException(ErrorCode.USER_NOT_FOUND,
                    "User not found with ID: " + id);
        }

        userRepository.deleteById(id);
        log.info("User deleted successfully with ID: {}", id);
    }

    private void validateUserRequest(UserRequest userRequest) {
        if (userRequest.getBalance() != null &&
                userRequest.getBalance().compareTo(BigDecimal.ZERO) < 0) {
            throw new ValidationException(ErrorCode.VALIDATION_ERROR,
                    "Balance cannot be negative");
        }
    }

    private UserResponse mapToUserResponse(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .balance(user.getBalance())
                .createdAt(user.getCreatedAt())
                .build();
    }
}