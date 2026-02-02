package com.interview.dao;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CandidateRegistrationResponseDao {
    private String message;
    private String token;
    private String tokenType;
    private String userId; 
    private String applicantProfileId; 
    private String resumeId; 
    private String lifecycleId; 
    private UserInfoDao user;
    
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class UserInfoDao {
        private String id; 
        private String email;
        private String role;
        private String firstName;
        private String lastName;
    }
}

