package com.lgvt.candidate_service.Response;

import com.lgvt.candidate_service.entity.CandidateType;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CandidateRes {
    private Long id;
    private String imageUrl;
    private String name;
    private CandidateType position;
    private String location;
}
