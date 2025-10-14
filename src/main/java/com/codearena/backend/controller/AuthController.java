package com.codearena.backend.controller;


import com.codearena.backend.dto.LoginRequestDTO;
import com.codearena.backend.dto.SignupRequestDTO;
import com.codearena.backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private UserService userService;

    @PostMapping("/signup")
    public ResponseEntity<?> registerBorrower(@RequestBody SignupRequestDTO request) {
        return ResponseEntity.ok(userService.createUser(request));
    }
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequestDTO request) {
        System.out.println("called");
        return ResponseEntity.ok(userService.login(request));
    }
}
