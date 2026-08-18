package com.bhavya.authservice.service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import com.bhavya.authservice.repository.UserRepository;
import com.bhavya.authservice.model.User;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final JWTService jwtService;

    public AuthService(UserRepository userRepository, JWTService jwtService) {
        this.userRepository = userRepository;
        this.jwtService = jwtService;
    }

    public String authenticateUser(String email, String password) {

        // Checking to see if the email exists in the database
        User user = userRepository.findByEmail(email);

        if (user == null) {
            throw new IllegalArgumentException("User with email " + email + " does not exist");
        }

        // Checking to see if password for the given email is correct
        
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(16);
        if (encoder.matches(password, user.getPassword())) {
            // authenticate the user and generate a JWT token to send back to the client
            String token = jwtService.generateToken(user);
            System.out.println("Generated token: " + token);
            return token;
        }
        else {
            throw new IllegalArgumentException("Invalid password for user with email " + email);
        }
    }

    // public void logoutUser(String email) {
    //     // Implement logout logic here
    //     // For example, you can invalidate the user's session or token
    //     jwtService.invalidateToken(email);
    // }
}
