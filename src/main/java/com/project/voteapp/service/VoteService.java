package com.project.voteapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.voteapp.entity.Candidate;
import com.project.voteapp.entity.Vote;
import com.project.voteapp.entity.Voter;
import com.project.voteapp.exception.ResourceNotFoundException;
import com.project.voteapp.exception.VoteNotAllowedException;
import com.project.voteapp.repository.CandidateRepo;
import com.project.voteapp.repository.VoteRepo;
import com.project.voteapp.repository.VoterRepo;

import jakarta.transaction.Transactional;

@Service
public class VoteService {
	
	@Autowired
	private VoteRepo voteRepo;
	@Autowired
	private VoterRepo voterRepo;
	@Autowired
	private CandidateRepo candidateRepo;
	
	@Transactional
	public Vote registerVote(int voterId,int candidateId) throws ResourceNotFoundException, VoteNotAllowedException {
		if(!voterRepo.existsById(voterId)) {
			throw new ResourceNotFoundException("Voter not found with id: "+voterId);
		}
		if(!candidateRepo.existsById(candidateId)) {
			throw new ResourceNotFoundException("Candidate not found with id: "+candidateId);
		}
		Voter voter=voterRepo.findById(voterId).get();
		if(voter.isHasVoted()) {
			throw new VoteNotAllowedException("Voter with the id: "+voterId+" Already voted");
		}
		Candidate candidate=candidateRepo.findById(candidateId).get();
		Vote vote=new Vote();
		vote.setVoter(voter);
		vote.setCandidate(candidate);
		//Update remaining candidate variables
		candidate.setVoteCount(candidate.getVoteCount()+1);
		candidateRepo.save(candidate);
		
		//Update remaining Voter Fields
		voter.setHasVoted(true);
		voter.setVote(vote);
		voterRepo.save(voter);
		return vote;
	}
	
	public List<Vote> getAllVotes(){
		return voteRepo.findAll();
	}
	
}
