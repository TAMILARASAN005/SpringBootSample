package com.example.demo.controller;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.UserService;
import com.example.demo.utils.Jwtutil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final Jwtutil jwtutil;

    // ✅ REGISTER API
    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody Map<String, String> body) {

        String email = body.get("email");
        String password = body.get("password");

        // check if email already exists
        if (userRepository.findByEmail(email).isPresent()) {
            return new ResponseEntity<>("Email already exists", HttpStatus.CONFLICT);
        }

        // encode password
        String encodedPassword = passwordEncoder.encode(password);

        // save user
        userService.createUser(
                User.builder()
                        .email(email)
                        .password(encodedPassword)
                        .build()
        );

        return new ResponseEntity<>("Successfully Registered", HttpStatus.CREATED);
    }

    // ✅ LOGIN API
    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody Map<String, String> body) {

        String email = body.get("email");
        String password = body.get("password");

        var userOptional = userRepository.findByEmail(email);

        // check user exists
        if (userOptional.isEmpty()) {
            return new ResponseEntity<>("User not Registered", HttpStatus.UNAUTHORIZED);
        }

        User user = userOptional.get();

        // ✅ CORRECT PASSWORD CHECK
        if (!passwordEncoder.matches(password, user.getPassword())) {
            return new ResponseEntity<>("Invalid Password", HttpStatus.UNAUTHORIZED);
        }

        // generate JWT token
        String token = jwtutil.generateToken(email);

        return ResponseEntity.ok(Map.of("token", token));
    }
}