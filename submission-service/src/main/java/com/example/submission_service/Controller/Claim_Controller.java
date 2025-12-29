package com.example.submission_service.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.submission_service.Entity.Claim;
import com.example.submission_service.Service.ClaimService;

@RestController
@RequestMapping("/claims")
public class Claim_Controller {
	@Autowired
	ClaimService claimService;
	
	@PostMapping("/submit")
	public Claim submitClaimcontr(Claim claim) {
		return claimService.submitClaimServ(claim);
	}
	
	@GetMapping("/{id}")
	public Claim getClaimById(@PathVariable Long id) {
		return claimService.getClaimById(id);
	}


}