package com.codearena.backend.service;

import com.codearena.backend.dto.AuthResponse;
import com.codearena.backend.dto.LoginRequestDTO;
import com.codearena.backend.dto.SignupRequestDTO;
import com.codearena.backend.entity.User;

public interface UserService {
    AuthResponse login(LoginRequestDTO request);
    User createUser(SignupRequestDTO request);
    User getCurrentUser();

}
