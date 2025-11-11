package com.project.voteapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.project.voteapp.entity.Voter;

@Repository
public interface VoterRepo extends JpaRepository<Voter, Integer>{
	public boolean existsByEmail(String email);
}
