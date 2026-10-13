//package com.example.helloworld.controller;
//
//
//import com.example.helloworld.models.User;
//import com.example.helloworld.repository.UserRepository;
//import com.example.helloworld.service.UserService;
//import com.example.helloworld.utils.JWTUtils;
//import lombok.RequiredArgsConstructor;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import java.util.Map;
//
//@RestController
//@RequiredArgsConstructor
//@RequestMapping("/auth")
//public class AuthController {
//    private final UserService userService;
//    private final UserRepository userRepository;
//    private final PasswordEncoder passwordEncoder;
//    private final JWTUtils jwtUtils;
//    @PostMapping("/register")
//    public ResponseEntity<String> registerUser(@RequestBody Map<String,String>body){
//            String email=body.get("email");
//            String password=passwordEncoder.encode(body.get("password"));
//
//            if(userRepository.findByEmail(email).isPresent()){
//                return new ResponseEntity<>("Email already exists", HttpStatus.CONFLICT);
//            }
//            userService.createUser(User.builder().email(email).password(password).build());
//            return new ResponseEntity<>("Successfully Registered", HttpStatus.CREATED);
//    }
//    @PostMapping("/login")
//    public ResponseEntity<?> loginUser(@RequestBody Map<String,String> body){
//        String email=body.get("email");
//        String password=body.get("password");
//
//
//        var userOptional = userRepository.findByEmail(email);
//        if(userOptional.isEmpty()){
//            return new ResponseEntity<>("User Not Registered", HttpStatus.UNAUTHORIZED);
//
//        }
//        User user = userOptional.get();
//        if(!passwordEncoder.matches(password,user.getPassword())){
//            return new ResponseEntity<>("Invalid User",HttpStatus.UNAUTHORIZED);
//        }
//        String token = jwtUtils.generateToken(email);
//        return ResponseEntity.ok(Map.of("token",token));
//
//
//    }
//}


package com.example.helloworld.controller;

import com.example.helloworld.models.User;
import com.example.helloworld.repository.UserRepository;
import com.example.helloworld.service.UserService;
import com.example.helloworld.utils.JWTUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JWTUtils jwtUtils;

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody Map<String, String> body) {

        String email = body.get("email");
        String rawPassword = body.get("password");

        if (email == null || email.isBlank()
                || rawPassword == null || rawPassword.isBlank()) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Email and password are required"));
        }

        email = email.trim();

        if (userRepository.findByEmail(email).isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("message", "Email already exists"));
        }

        String encodedPassword = passwordEncoder.encode(rawPassword);

        User user = User.builder()
                .email(email)
                .password(encodedPassword)
                .build();

        userService.createUser(user);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("message", "Successfully registered"));
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody Map<String, String> body) {

        String email = body.get("email");
        String password = body.get("password");

        if (email == null || email.isBlank()
                || password == null || password.isBlank()) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Email and password are required"));
        }

        email = email.trim();

        var userOptional = userRepository.findByEmail(email);

        if (userOptional.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Invalid email or password"));
        }

        User user = userOptional.get();

        if (!passwordEncoder.matches(password, user.getPassword())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Invalid email or password"));
        }

        String token = jwtUtils.generateToken(email);

        return ResponseEntity.ok(Map.of("token", token));
    }
}


