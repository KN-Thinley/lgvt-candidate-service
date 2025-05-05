package com.lgvt.candidate_service.entity;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.lgvt.candidate_service.entity.CandidateType;
import com.lgvt.candidate_service.entity.LocationType;
import com.lgvt.candidate_service.dao.ImageDocument;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

@Entity
@Table(name = "candidate")
@Data
public class Candidate {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long candidateId;

    @Column(nullable = false)
    @NotBlank(message = "Name is required")
    private String name;

    @Column(name = "election_id", nullable = true)
    @NotNull(message = "Election ID is required")
    private Long electionId;

    @Column(nullable = false)
    @NotBlank(message = "Dzongkhag is required")
    private String dzongkhag;

    @Column(nullable = false)
    @NotBlank(message = "Gewog is required")
    private String gewog;

    @Column(name = "created_by", nullable = true)
    @NotNull(message = "Created By is required")
    private Long createdBy;

    @Column(name = "created_at", nullable = false, updatable = false)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "updated_at")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updatedAt;

    @Embedded
    private ImageDocument profileImageUrl;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CandidateType position;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LocationType location;
}
