package com.example.submission_service.Service;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.submission_service.Entity.Claim;
import com.example.submission_service.Repository.ClaimRepository;

@Service
public class ClaimService {
	
	@Autowired
	ClaimRepository claimRepository;

	public Claim submitClaimServ(Claim claim) {
		claim.setStatus("Submitted");
		claim.setCreatedDate(LocalDateTime.now());
		return claimRepository.save(claim);
	}

	public Claim getClaimById(Long id) {
        Optional<Claim> claim = claimRepository.findById(id);
        return claim.orElse(null);
    }
}