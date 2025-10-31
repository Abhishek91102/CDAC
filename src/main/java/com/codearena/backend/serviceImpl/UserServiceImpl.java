package com.codearena.backend.serviceImpl;

import com.codearena.backend.dto.AuthResponse;
import com.codearena.backend.dto.LoginRequestDTO;
import com.codearena.backend.dto.SignupRequestDTO;
import com.codearena.backend.entity.User;
import com.codearena.backend.exception.BadRequestException;
import com.codearena.backend.exception.InvalidCredentialsException;
import com.codearena.backend.exception.ResourceAlreadyExistsException;
import com.codearena.backend.repository.RoleRepository;
import com.codearena.backend.repository.UserRepository;
import com.codearena.backend.service.UserService;
import com.codearena.backend.utils.constant.AppConstant;
import com.codearena.backend.utils.security.JWTHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private RoleRepository roleRepository;
    @Autowired
    private UserDetailsService userDetailsService;
    @Autowired
    private JWTHelper helper;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public AuthResponse login(LoginRequestDTO request) {
        User user = userRepository.findByUsername(request.getEmail())
                .orElseThrow(() -> new InvalidCredentialsException("Invalid credentials"));


        UserDetails userDetails = userDetailsService.loadUserByUsername(request.getEmail());

        String jwtToken = helper.generateToken(userDetails);


        return AuthResponse.builder().jwtToken(jwtToken).build();
    }

    @Override
    public User createUser(SignupRequestDTO request) {
        if (userRepository.findByUsername(request.getEmail()).isPresent()) {
            throw new ResourceAlreadyExistsException("Email already in exist please sign in ");
        }
        if (request.getPassword() == null) {
            throw new BadRequestException("password is required");
        }
        User user = new User();
//        user.setName(request.getName());
//        user.setEmail(request.getEmail());
        user.setUsername(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        if (request.getRole().equals(AppConstant.PLAYER)){

            user.setRole(roleRepository.findByName(AppConstant.PLAYER).get());
        }
        if (request.getRole().equals(AppConstant.INTERVIEWER)){

            user.setRole(roleRepository.findByName(AppConstant.INTERVIEWER).get());
        }

        user=userRepository.save(user);
        return user;
    }

    @Override
    public User getCurrentUser() {
        System.out.println("Authenticated username from SecurityContext: " +
                SecurityContextHolder.getContext().getAuthentication().getName());
        return userRepository.findByUsername(SecurityContextHolder.getContext().getAuthentication().getName()).orElse(null);
    }
}
