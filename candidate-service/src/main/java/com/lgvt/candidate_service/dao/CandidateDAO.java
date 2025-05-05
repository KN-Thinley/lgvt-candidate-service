package com.lgvt.candidate_service.dao;

import com.lgvt.candidate_service.entity.Candidate;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CandidateDAO extends JpaRepository<Candidate, Long> {
    List<Candidate> findByElectionIdAndDzongkhagAndGewog(Long electionId, String dzongkhag, String gewog);
}
