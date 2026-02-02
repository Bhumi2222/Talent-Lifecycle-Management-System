package com.interview.serviceimpl;

import com.interview.dao.LoginRequestDao;
import com.interview.dao.LoginResponseDao;
import com.interview.entity.ApplicantProfileEntity;
import com.interview.entity.UserEntity;
import com.interview.exception.ErrorCode;
import com.interview.repository.ApplicantProfileRepository;
import com.interview.repository.UserRepository;
import com.interview.service.AuthService;
import com.interview.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    
    private final UserRepository userRepository;
    private final ApplicantProfileRepository applicantProfileRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    
    @Override
    @Transactional(readOnly = true)
    public LoginResponseDao login(LoginRequestDao request) {
        log.info("Attempting login for email: {}", request.getEmail());
        
        UserEntity user = userRepository.findByEmailAndActive(request.getEmail())
                .orElseThrow(() -> new BadCredentialsException(ErrorCode.INVALID_CREDENTIALS.getMessage()));
        
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            log.warn("Invalid password for email: {}", request.getEmail());
            throw new BadCredentialsException(ErrorCode.INVALID_CREDENTIALS.getMessage());
        }
        
        String token = jwtUtil.generateToken(user.getId(), user.getEmail(), user.getRole().name());
        
        // Get applicant profile if exists
        Optional<ApplicantProfileEntity> profileOpt = applicantProfileRepository.findByUserId(user.getId());
        
        LoginResponseDao.UserInfoDao.UserInfoDaoBuilder userInfoBuilder = LoginResponseDao.UserInfoDao.builder()
                .id(user.getId().toString())
                .email(user.getEmail())
                .role(user.getRole().name());
        
        if (profileOpt.isPresent()) {
            ApplicantProfileEntity profile = profileOpt.get();
            userInfoBuilder.firstName(profile.getFirstName())
                    .lastName(profile.getLastName());
        }
        
        log.info("Login successful for email: {}", request.getEmail());
        
        return LoginResponseDao.builder()
                .token(token)
                .tokenType("Bearer")
                .user(userInfoBuilder.build())
                .build();
    }
}

