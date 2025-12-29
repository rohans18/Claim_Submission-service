package com.example.submission_service.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.submission_service.Entity.Claim;

@Repository
public interface ClaimRepository extends JpaRepository<Claim,Long>{
	
}


