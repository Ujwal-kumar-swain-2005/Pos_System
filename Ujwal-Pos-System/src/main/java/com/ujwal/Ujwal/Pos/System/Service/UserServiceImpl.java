package com.ujwal.Ujwal.Pos.System.Service;

import com.ujwal.Ujwal.Pos.System.Entity.User;
import com.ujwal.Ujwal.Pos.System.Interface.UserService;
import com.ujwal.Ujwal.Pos.System.Repository.UserRepository;
import com.ujwal.Ujwal.Pos.System.confrig.JwtProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private JwtProvider jwtProvider;

    @Override
    public User getUserFromJwtToken(String token) {
        String cleanToken = cleanJwtToken(token);

        if (cleanToken == null || cleanToken.isEmpty()) {
            throw new IllegalArgumentException("Token cannot be null or empty");
        }

        try {
            String email = jwtProvider.getUsernameFromToken(cleanToken);
            return userRepository.findByEmail(email)
                    .orElseThrow(() -> new RuntimeException("User not found with email: " + email));
        } catch (Exception e) {
            throw new RuntimeException("Invalid token or user not found", e);
        }
    }

    @Override
    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found with email: " + email));
    }

    @Override
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    }

    @Override
    public User getCurrentUser(String jwt) {

        if (jwt != null && !jwt.isBlank()) {
            return getUserFromJwtToken(jwt);
        }
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new RuntimeException("No authenticated user found");
        }

        String email = null;
        Object principal = authentication.getPrincipal();

        if (principal instanceof UserDetails userDetails) {
            email = userDetails.getUsername();
        } else if (principal instanceof String str) {
            email = str;
        } else {
            email = authentication.getName();
        }

        if (email == null || email.isEmpty()) {
            throw new RuntimeException("Cannot extract email from authentication");
        }

        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found with email: " ));
    }

    private String cleanJwtToken(String token) {
        if (token == null) {
            return null;
        }

        if (token.startsWith("Bearer ")) {
            token = token.substring(7);
        }

        return token.replaceAll("\\s+", "");
    }
}
