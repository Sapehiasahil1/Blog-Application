package com.example.BlogApplicationProject.service;

import com.example.BlogApplicationProject.entity.Authorities;
import com.example.BlogApplicationProject.entity.User;
import com.example.BlogApplicationProject.exception.custom.DuplicateCredentialException;
import com.example.BlogApplicationProject.exception.custom.ResourceNotFoundException;
import com.example.BlogApplicationProject.repository.AuthoritiesRepository;
import com.example.BlogApplicationProject.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final AuthoritiesRepository authoritiesRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, AuthoritiesRepository authoritiesRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.authoritiesRepository = authoritiesRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User addUser(User user, int roleId) {
        if (userRepository.existsByUserName(user.getUserName())) {
            throw new DuplicateCredentialException("Username " + user.getUserName() + " is already taken.");
        }

        if(userRepository.existsByEmail(user.getEmail())) {
            throw new DuplicateCredentialException("Email " + user.getEmail() + " is already taken.");
        }

        Authorities authority = authoritiesRepository.findById(roleId)
                .orElseThrow(() -> new ResourceNotFoundException("Role not found with id: " + roleId));

        user.setAuthority(authority);
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        return userRepository.save(user);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }


    public User getUserById(int userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));
    }

    public User getUserByUserName(String username) {
        return userRepository.findByUserName(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with username " + username));
    }
}
