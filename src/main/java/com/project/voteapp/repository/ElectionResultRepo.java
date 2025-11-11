package com.project.voteapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.project.voteapp.entity.ElectionResult;

@Repository
public interface ElectionResultRepo extends JpaRepository<ElectionResult, Integer> {
	public ElectionResult findByElectionName(String electionName);
}
