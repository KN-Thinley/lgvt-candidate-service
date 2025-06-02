package com.lgvt.audit_log_service.service;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import com.lgvt.candidate_service.dao.CandidateDAO;
import com.lgvt.candidate_service.entity.Candidate;
import com.lgvt.candidate_service.feign.UserFeign;
import com.lgvt.candidate_service.service.CandidateService;
import com.lgvt.candidate_service.service.CloudinaryService;

@ExtendWith(MockitoExtension.class)
public class CandidateServiceTest {
    @Mock
    CandidateDAO candidateDAO;

    @InjectMocks
    CandidateService candidateService;

    @Mock
    CloudinaryService cloudinaryService;

    @Mock
    UserFeign userFeign;

    @Test
    void createCandidateShouldAddCandidateSuccessfully() {
        // Data Prep
        Candidate candidate = new Candidate();
        // candidate.setCreatedBy(1L);

        // Mocking
        Mockito.when(candidateDAO.save(candidate)).thenReturn(candidate);
        Mockito.when(userFeign.checkIfUserExists(1)).thenReturn(ResponseEntity.ok(true));
        // ImageDocument imageDoc = new ImageDocument("url", "publicId");
        // Mockito.when(cloudinaryService.uploadImage(any())).thenReturn(imageDoc);

        // Calling method
        Candidate result = candidateService.createCandidate(candidate, null, 0);

        // Assertions
        assertNotNull(result);
        Assertions.assertEquals(candidate, result);
    }
}
