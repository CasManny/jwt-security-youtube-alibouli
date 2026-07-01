package com.spring_security.jwt_spring_security.user.impl;

import com.spring_security.jwt_spring_security.exceptions.BusinessExceptions;
import com.spring_security.jwt_spring_security.exceptions.ErrorCode;
import com.spring_security.jwt_spring_security.user.User;
import com.spring_security.jwt_spring_security.user.UserMapper;
import com.spring_security.jwt_spring_security.user.UserRepository;
import com.spring_security.jwt_spring_security.user.UserService;
import com.spring_security.jwt_spring_security.user.request.ChangePasswordRequest;
import com.spring_security.jwt_spring_security.user.request.ProfileUpdateRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void updateProfileInfo(ProfileUpdateRequest request, String userId) {
        final User savedUser = this.userRepository.findById(userId)
                .orElseThrow(() -> new BusinessExceptions(ErrorCode.USER_NOT_FOUND, userId));
        this.userMapper.mergeUserInfo(savedUser, request);
        this.userRepository.save(savedUser);
    }

    @Override
    public void changePassword(ChangePasswordRequest request, String userId) {
        if(!request.getNewPassword().equals(request.getConfirmNewPassword())) {
            throw new BusinessExceptions(ErrorCode.CHANGE_PASSWORD_MISMATCH);
        }
        final User savedUser = this.userRepository.findById(userId)
                .orElseThrow(() -> new BusinessExceptions(ErrorCode.USER_NOT_FOUND, userId) );

        if(!this.passwordEncoder.matches(request.getCurrentPassword(), savedUser.getPassword())) {
            throw new BusinessExceptions(ErrorCode.INVALID_CURRENT_PASSWORD);
        }

        final String hashedPassword = this.passwordEncoder.encode(request.getNewPassword());

        savedUser.setPassword(hashedPassword);
        this.userRepository.save(savedUser);
    }

    @Override
    public void deactivateAccount(String userId) {
        final User user = this.userRepository.findById(userId)
                .orElseThrow(() -> new UsernameNotFoundException("user not found"));

        if(!user.isEnabled()) {
            throw new BusinessExceptions(ErrorCode.ACCOUNT_ALREADY_DEACTIVATED);
        }
        user.setEnabled(false);
        this.userRepository.save(user);
    }

    @Override
    public void reactivateAccount(String userId) {
        final User user = this.userRepository.findById(userId)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        if(user.isEnabled()) {
           throw new BusinessExceptions(ErrorCode.ACCOUNT_ALREADY_ACTIVATED);
        }
        user.setEnabled(true);
        this.userRepository.save(user);
    }

    @Override
    public void deleteAccount(String userId) {

    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return this.userRepository.findByEmailIgnoreCase(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
    }
}
