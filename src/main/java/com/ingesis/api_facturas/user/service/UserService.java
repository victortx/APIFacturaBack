package com.ingesis.api_facturas.user.service;

import com.ingesis.api_facturas.user.dto.UserCreateRequest;
import com.ingesis.api_facturas.user.dto.UserDto;
import com.ingesis.api_facturas.user.dto.UserUpdateRequest;
import com.ingesis.api_facturas.user.model.User;
import com.ingesis.api_facturas.user.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<UserDto> getAll() {
        return userRepository.findAll().stream()
                .map(this::toDto)
                .toList();
    }

    public UserDto getById(Long id) {
        User u = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return toDto(u);
    }

    public UserDto create(UserCreateRequest request) {
        User u = new User();
        u.setUsername(request.getUsername());
        u.setEmail(request.getEmail());
        u.setPassword(passwordEncoder.encode(request.getPassword()));
        u.setActive(true);
        u.setRole("ROLE_USER");
        return toDto(userRepository.save(u));
    }

    public UserDto update(Long id, UserUpdateRequest request) {
        User u = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        u.setUsername(request.getUsername());
        u.setEmail(request.getEmail());

        if (request.getPassword() != null && !request.getPassword().isBlank()) {
            u.setPassword(passwordEncoder.encode(request.getPassword()));
        }

        return toDto(userRepository.save(u));
    }

    public UserDto deactivate(Long id) {
        User u = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        u.setActive(false);
        return toDto(userRepository.save(u));
    }

    private UserDto toDto(User u) {
        UserDto dto = new UserDto();
        dto.setId(u.getId());
        dto.setUsername(u.getUsername());
        dto.setEmail(u.getEmail());
        dto.setActive(u.isActive());
        dto.setRole(u.getRole());
        return dto;
    }
}
