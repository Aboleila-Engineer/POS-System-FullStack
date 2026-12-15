package com.saad.pos.Controller;

import com.saad.pos.DTO.LoginRequest;
import com.saad.pos.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import com.saad.pos.Service.JwtService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private PasswordEncoder encoder;

    @Autowired
    private JwtService jwtService;


    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest request) {
        if (request.getUsername() == null || request.getPassword() == null) {
            return ResponseEntity.badRequest().body("MISSING CREDENTIALS");
        }

        var account = userRepo.findByUsername(request.getUsername());
        if (account.isPresent() && encoder.matches(
                request.getPassword(), account.get().getPasswordHash())) {
            return ResponseEntity.ok(jwtService.generateToken(account.get().getUsername()));
        }

        return ResponseEntity.status(401).body("BAD CREDENTIALS");
    }
}