package com.spring_security.jwt_spring_security.auth.impl;

import com.spring_security.jwt_spring_security.auth.AuthenticationService;
import com.spring_security.jwt_spring_security.auth.request.AuthenticationRequest;
import com.spring_security.jwt_spring_security.auth.request.RefreshRequest;
import com.spring_security.jwt_spring_security.auth.request.RegistrationRequest;
import com.spring_security.jwt_spring_security.auth.response.AuthenticationResponse;
import com.spring_security.jwt_spring_security.exceptions.BusinessExceptions;
import com.spring_security.jwt_spring_security.exceptions.ErrorCode;
import com.spring_security.jwt_spring_security.roles.RoleRepository;
import com.spring_security.jwt_spring_security.roles.Roles;
import com.spring_security.jwt_spring_security.security.JwtService;
import com.spring_security.jwt_spring_security.user.User;
import com.spring_security.jwt_spring_security.user.UserMapper;
import com.spring_security.jwt_spring_security.user.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthenticationServiceImpl implements AuthenticationService{
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final UserMapper userMapper;


    @Override
    public AuthenticationResponse login(AuthenticationRequest request) {
        final Authentication auth = this.authenticationManager.authenticate(
               new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );
        final User user = (User) auth.getPrincipal();
        final String token = this.jwtService.generateAccessToken(user.getUsername());
        final String refreshToken = this.jwtService.generateRefreshToken(user.getUsername());
        final String tokenType = "Bearer";

        return AuthenticationResponse.builder()
                                    .accessToken(token)
                                    .refreshToken(refreshToken)
                                    .tokenType(tokenType)
                                    .build();

    }

    @Override
    @Transactional
    public void register(RegistrationRequest request) {
        checkUserEmail(request.getEmail());
        checkUserPhoneNumber(request.getPhoneNumber());
        checkPasswords(request.getPassword(), request.getConfirmPassword());

        final Roles userRole = this.roleRepository.findByName("ROLE_USER")
                                                    .orElseThrow(() -> new EntityNotFoundException("Role user don't exists"));

        final List<Roles> roles = new ArrayList<>();
        roles.add(userRole);

        final User user = this.userMapper.toUser(request);
        user.setRoles(roles);
        log.debug("Saving user {}", user);
        this.userRepository.save(user);

    }

    @Override
    public AuthenticationResponse refreshToken(RefreshRequest request) {
        final String newAccessToken = this.jwtService.generateAccessToken(request.getRefreshToken());
        final String tokenType = "Bearer";
        return AuthenticationResponse.builder()
                .accessToken(newAccessToken)
                .refreshToken(request.getRefreshToken())
                .tokenType(tokenType)
                .build();
    }

    private void checkPasswords(String password, String confirmPassword) {
        final boolean isEqual = password == null || password.equals(confirmPassword);
        if(!isEqual) {
            throw new BusinessExceptions(ErrorCode.PASSWORD_MISMATCH);
        }
    }

    private void checkUserPhoneNumber(String phoneNumber) {
        final boolean phoneNumberExists = this.userRepository.existsByPhoneNumber(phoneNumber);
        if(phoneNumberExists) {
            throw new BusinessExceptions(ErrorCode.PHONE_NUMBER_ALREADY_EXISTS);
        }
    }

    private void checkUserEmail(String email) {
        final boolean emailExists = this.userRepository.existsByEmailIgnoreCase(email);
        if(emailExists) {
            throw new BusinessExceptions(ErrorCode.EMAIL_ALREADY_EXISTS);
        }
    }

}
