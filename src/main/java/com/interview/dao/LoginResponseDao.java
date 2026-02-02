package com.interview.dao;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoginResponseDao {
    private String token;
    private String tokenType = "Bearer";
    private UserInfoDao user;
    
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class UserInfoDao {
        private String id; // UUID as String
        private String email;
        private String role;
        private String firstName;
        private String lastName;
    }
}

