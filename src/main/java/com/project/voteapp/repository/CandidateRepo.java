package com.project.voteapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.project.voteapp.entity.Candidate;

@Repository
public interface CandidateRepo extends JpaRepository<Candidate, Integer>{
	public boolean existsByName(String name);

	public List<Candidate> findAllByOrderByVoteCountDesc();
}
