package com.lgvt.candidate_service.rest;

import com.lgvt.candidate_service.Response.CandidateRes;
import com.lgvt.candidate_service.entity.Candidate;
import com.lgvt.candidate_service.entity.CandidateType;
import com.lgvt.candidate_service.entity.LocationType;
import com.lgvt.candidate_service.service.CandidateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/candidates")
public class CandidateController {
    @Autowired
    private CandidateService candidateService;

    @PostMapping("/v1/election/{electionId}")
    public ResponseEntity<Candidate> createCandidateV2(@PathVariable Long electionId, @RequestPart Candidate candidate,
            @RequestPart MultipartFile file) {
        Candidate savedCandidate = candidateService.createCandidate(candidate, file, electionId);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedCandidate);
    }

    @PostMapping(value = "/election/{electionId}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Candidate> createCandidate(
            @PathVariable Long electionId,
            @RequestParam("name") String name,
            @RequestParam("dzongkhag") String dzongkhag,
            @RequestParam("gewog") String gewog,
            @RequestParam("createdBy") Long createdBy,
            @RequestParam("position") CandidateType position,
            @RequestParam("location") LocationType location,
            @RequestPart("file") MultipartFile file) {
        Candidate candidate = new Candidate();
        candidate.setName(name);
        candidate.setElectionId(electionId);
        candidate.setDzongkhag(dzongkhag);
        candidate.setGewog(gewog);
        candidate.setCreatedBy(createdBy);
        candidate.setPosition(position);
        candidate.setLocation(location);

        // `createdAt` will be set automatically using default value in the entity

        Candidate savedCandidate = candidateService.createCandidate(candidate, file, electionId);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedCandidate);
    }

    @GetMapping("/election/{electionId}")
    public ResponseEntity<List<CandidateRes>> getAllCandidates(@PathVariable Long electionId) {
        return ResponseEntity.ok(candidateService.getAllCandidates(electionId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Candidate> getCandidateById(@PathVariable Long id) {
        return ResponseEntity.ok(candidateService.getCandidateById(id).get());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Candidate> updateCandidate(@PathVariable Long id, @RequestPart Candidate candidate,
            @RequestPart(required = false) MultipartFile file) {

        Candidate updatedCandidate = candidateService.updateCandidate(id, candidate, file);
        if (updatedCandidate != null) {
            return ResponseEntity.ok(updatedCandidate);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCandidate(@PathVariable Long id) {
        candidateService.deleteCandidate(id);
        return ResponseEntity.noContent().build();
    }

    // Get candidates by election ID and full location
    @GetMapping("/election/{electionId}/location")
    public List<Candidate> getCandidatesByLocation(
            @PathVariable Long electionId,
            @RequestParam String dzongkhag,
            @RequestParam String gewog) {
        return candidateService.getCandidatesByLocation(electionId, dzongkhag, gewog);
    }

    @GetMapping("/exists/{id}")
    public ResponseEntity<Boolean> candidateExists(@PathVariable Long id) {
        boolean exists = candidateService.checkCandidateExists(id);
        return ResponseEntity.ok(exists);
    }
}
