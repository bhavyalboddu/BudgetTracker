package com.bhavya.authservice.service;

import org.springframework.stereotype.Service;
import com.bhavya.authservice.repository.UserRepository;
import com.bhavya.authservice.model.User;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
 

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    public void deleteUserByEmail(String email) {
        userRepository.deleteByEmail(email);
    }

    public User getUserById(long id) {
        return userRepository.findById(id).orElse(null);
    }

    public void deleteUserById(long id) {
        userRepository.deleteById(id);
    }

    public User createUser(User user) {
        // check if the user already exists
        if (userRepository.findByEmail(user.getEmail()) != null) {
            throw new IllegalArgumentException("User with email " + user.getEmail() + " already exists");
        }

        // check if the password meets the requirements
        if (!user.getPassword().matches("(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]{6,}")) {
            throw new IllegalArgumentException("Password must be minimum 6 characters, at least one letter and one number");
        }

        // make sure inserted password is hashed before saving to the database
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(16);
        String hashedPassword = encoder.encode(user.getPassword());
        user.setPassword(hashedPassword);
        return userRepository.save(user);
    }
}
