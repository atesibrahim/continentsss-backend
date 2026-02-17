package com.example.app.service;

import com.example.app.dto.UserDTO;
import com.example.app.exception.BadRequestException;
import com.example.app.exception.ConflictException;
import com.example.app.exception.ResourceNotFoundException;
import com.example.app.model.User;
import com.example.app.repository.UserRepository;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

public class UserService {

    private final UserRepository userRepository;
    private final AuditLogService auditLogService;

    public UserDTO createUser(UserDTO dto) {
        log.info("Creating new user with email: {}", dto.getEmail());

        if (dto.getEmail() == null || dto.getEmail().isBlank()) {
            throw new BadRequestException("Email cannot be empty");
        }

        if (dto.getUsername() == null || dto.getUsername().isBlank()) {
            throw new BadRequestException("Username cannot be empty");
        }

        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new ConflictException("User with email already exists: " + dto.getEmail());
        }

        if (userRepository.existsByUsername(dto.getUsername())) {
            throw new ConflictException("User with username already exists: " + dto.getUsername());
        }

        User user = User.builder()
                .email(dto.getEmail().trim().toLowerCase())
                .username(dto.getUsername().trim())
                .firstName(dto.getFirstName() != null ? dto.getFirstName().trim() : null)
                .lastName(dto.getLastName() != null ? dto.getLastName().trim() : null)
                .build();

        User savedUser = userRepository.save(user);
        auditLogService.logAction(savedUser.getId(), "CREATE", "User", savedUser.getId());

        log.info("User created successfully: {}", savedUser.getId());
        return mapToDTO(savedUser);
    }

    @Transactional(readOnly = true)
    public UserDTO getUserById(UUID userId) {
        log.info("Fetching user: {}", userId);

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

        return mapToDTO(user);
    }

    @Transactional(readOnly = true)
    public UserDTO getUserByEmail(String email) {
        log.info("Fetching user by email: {}", email);

        if (email == null || email.isBlank()) {
            throw new BadRequestException("Email cannot be empty");
        }

        User user = userRepository.findByEmail(email.toLowerCase())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + email));

        return mapToDTO(user);
    }

    @Transactional(readOnly = true)
    public UserDTO getUserByUsername(String username) {
        log.info("Fetching user by username: {}", username);

        if (username == null || username.isBlank()) {
            throw new BadRequestException("Username cannot be empty");
        }

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with username: " + username));

        return mapToDTO(user);
    }

    @Transactional(readOnly = true)
    public Page<UserDTO> getAllUsers(Pageable pageable) {
        log.info("Fetching all users with pagination");

        return userRepository.findAll(pageable)
                .map(this::mapToDTO);
    }

    public UserDTO updateUser(UUID userId, UserDTO dto) {
        log.info("Updating user: {}", userId);

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

        if (dto.getEmail() != null && !dto.getEmail().isBlank()) {
            String newEmail = dto.getEmail().trim().toLowerCase();
            if (!newEmail.equals(user.getEmail()) && userRepository.existsByEmail(newEmail)) {
                throw new ConflictException("User with email already exists: " + newEmail);
            }
            user.setEmail(newEmail);
        }

        if (dto.getUsername() != null && !dto.getUsername().isBlank()) {
            String newUsername = dto.getUsername().trim();
            if (!newUsername.equals(user.getUsername()) && userRepository.existsByUsername(newUsername)) {
                throw new ConflictException("User with username already exists: " + newUsername);
            }
            user.setUsername(newUsername);
        }

        if (dto.getFirstName() != null && !dto.getFirstName().isBlank()) {
            user.setFirstName(dto.getFirstName().trim());
        }

        if (dto.getLastName() != null && !dto.getLastName().isBlank()) {
            user.setLastName(dto.getLastName().trim());
        }

        User updatedUser = userRepository.save(user);
        auditLogService.logAction(userId, "UPDATE", "User", userId);

        log.info("User updated successfully: {}", userId);
        return mapToDTO(updatedUser);
    }

    public void deleteUser(UUID userId) {
        log.info("Deleting user: {}", userId);

        if (!userRepository.existsById(userId)) {
            throw new ResourceNotFoundException("User not found with id: " + userId);
        }

        userRepository.deleteById(userId);
        auditLogService.logAction(userId, "DELETE", "User", userId);

        log.info("User deleted successfully: {}", userId);
    }

    @Transactional(readOnly = true)
    public boolean existsById(UUID userId) {
        return userRepository.existsById(userId);
    }

    @Transactional(readOnly = true)
    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }

    @Transactional(readOnly = true)
    public boolean existsByUsername(String username) {
        return userRepository.existsByUsername(username);
    }

    private UserDTO mapToDTO(User user) {
        return UserDTO.builder()
                .id(user.getId())
                .email(user.getEmail())
                .username(user.getUsername())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .build();
    }
}