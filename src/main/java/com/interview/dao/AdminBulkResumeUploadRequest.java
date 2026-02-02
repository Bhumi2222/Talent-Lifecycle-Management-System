package com.interview.dao;


import java.util.UUID;
import lombok.Data;
import java.util.List;
@Data
public class AdminBulkResumeUploadRequest {

    private List<UserResumeMapping> users;

    @Data
    public static class UserResumeMapping {
         private UUID userId;
         private List<String> resumeKeys;
    }
    
}

    
