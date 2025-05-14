package com.lgvt.candidate_service.service;

import com.lgvt.candidate_service.Response.CandidateRes;
import com.lgvt.candidate_service.dao.CandidateDAO;
import com.lgvt.candidate_service.dao.ImageDocument;
import com.lgvt.candidate_service.entity.Candidate;
import com.lgvt.candidate_service.exception.ResourceNotFoundException;
import com.lgvt.candidate_service.feign.UserFeign;
import com.lgvt.candidate_service.utils.FileUploadUtil;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class CandidateService {
    @Autowired
    private CandidateDAO candidateDAO;

    @Autowired
    private CloudinaryService cloudinaryService;

    // OpenFeign Demo
    @Autowired
    private UserFeign userFeign;

    public Candidate createCandidate(Candidate candidate, MultipartFile imageFile) {
        // Upload to Cloudinary if image is present
        if (imageFile != null && !imageFile.isEmpty()) {
            ImageDocument imageDocument = uploadImage(imageFile);
            candidate.setProfileImageUrl(imageDocument);
        }

        // Set creation timestamp
        candidate.setCreatedAt(LocalDateTime.now());

        // Save to DB
        return candidateDAO.save(candidate);
    }

    public List<CandidateRes> getAllCandidates() {
        return candidateDAO.findAll().stream().map(candidate -> new CandidateRes(
                candidate.getCandidateId(),
                candidate.getProfileImageUrl() != null ? candidate.getProfileImageUrl().getImageCloudinaryUrl() : null,
                candidate.getName(),
                candidate.getPosition(),
                candidate.getDzongkhag() + " - " + candidate.getGewog())).toList();
    }

    public Optional<Candidate> getCandidateById(Long id) {
        Optional<Candidate> candidate = candidateDAO.findById(id);
        if (candidate.isEmpty()) {
            throw new ResourceNotFoundException("Candidate with ID " + id + " not found.");
        }
        return candidate;
    }

    public Candidate updateCandidate(Long id, Candidate updatedCandidate, MultipartFile imageFile) {
        Candidate candidate = candidateDAO.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Candidate with ID " + id + " not found."));

        // Update fields...
        candidate.setName(updatedCandidate.getName());
        candidate.setDzongkhag(updatedCandidate.getDzongkhag());
        candidate.setGewog(updatedCandidate.getGewog());
        candidate.setUpdatedAt(updatedCandidate.getUpdatedAt());
        candidate.setPosition(updatedCandidate.getPosition());
        candidate.setLocation(updatedCandidate.getLocation());

        if (imageFile != null && !imageFile.isEmpty()) {
            if (candidate.getProfileImageUrl() != null) {
                String publicId = candidate.getProfileImageUrl().getImageCloudinaryId();
                deleteImageFromCloudinary(publicId);
            }
            ImageDocument imageDocument = uploadImage(imageFile);
            candidate.setProfileImageUrl(imageDocument);
        }

        return candidateDAO.save(candidate);
    }

    public void deleteCandidate(Long id) {
        if (!candidateDAO.existsById(id)) {
            throw new ResourceNotFoundException("Candidate with ID " + id + " not found.");
        }
        candidateDAO.deleteById(id);
    }

    public List<Candidate> getCandidatesByLocation(Long electionId, String dzongkhag, String gewog) {
        return candidateDAO.findByElectionIdAndDzongkhagAndGewog(electionId, dzongkhag, gewog);
    }

    // Utility
    public ImageDocument uploadImage(final MultipartFile imageFile) {
        FileUploadUtil.assertAllowed(imageFile, FileUploadUtil.IMAGE_PATTERN);
        final String fileName = FileUploadUtil.getFileName(imageFile.getOriginalFilename());
        final ImageDocument response = cloudinaryService.uploadFile(imageFile, fileName);
        return response;
    }

    // Utility
    public void deleteImageFromCloudinary(String publicId) {
        cloudinaryService.deleteFile(publicId);
    }

    // OpenFeign demo
    public String hello() {
        return userFeign.hello();
    }
}
