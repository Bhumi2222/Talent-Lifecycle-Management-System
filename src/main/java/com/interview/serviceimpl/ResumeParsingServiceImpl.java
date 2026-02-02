package com.interview.serviceimpl;

import com.interview.exception.ResumeParsingException;
import com.interview.service.ResumeParsingService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class ResumeParsingServiceImpl implements ResumeParsingService {
    
    private final RestTemplate restTemplate;
    
    @Value("${resume-parser.service-url}")
    private String resumeParserServiceUrl;
    
    @Value("${resume-parser.timeout-ms:30000}")
    private Long timeoutMs;
    
    @Override
    public Map<String, Object> parseResume(MultipartFile resumeFile) {
        log.info("Calling Python resume parsing service: {}", resumeParserServiceUrl);
        
        try {
            // Prepare multipart request
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.MULTIPART_FORM_DATA);
            
            MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
            body.add("file", resumeFile.getResource());
            
            HttpEntity<MultiValueMap<String, Object>> requestEntity = new HttpEntity<>(body, headers);
            
            // Call Python service
            @SuppressWarnings("unchecked")
            ResponseEntity<Map> response = restTemplate.exchange(
                    resumeParserServiceUrl,
                    HttpMethod.POST,
                    requestEntity,
                    Map.class
            );
            
            if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
                log.info("Resume parsing successful");
                @SuppressWarnings("unchecked")
                Map<String, Object> result = (Map<String, Object>) response.getBody();
                return result;
            } else {
                throw new ResumeParsingException("Resume parsing service returned non-success status");
            }
            
        } catch (Exception e) {
            log.error("Error calling resume parsing service", e);
            throw new ResumeParsingException("Failed to parse resume: " + e.getMessage(), e);
        }
    }
}

