package com.project.voteapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.voteapp.entity.Candidate;
import com.project.voteapp.entity.Vote;
import com.project.voteapp.entity.Voter;
import com.project.voteapp.exception.DupilicateResourceException;
import com.project.voteapp.exception.ResourceNotFoundException;
import com.project.voteapp.repository.CandidateRepo;
import com.project.voteapp.repository.VoterRepo;

import jakarta.transaction.Transactional;

@Service
public class VoterService {
	@Autowired
	private VoterRepo voterRepo;
	@Autowired
	private CandidateRepo candidateRepo;
	
	public Voter registerVoter(Voter voter) throws DupilicateResourceException {
		if(voterRepo.existsByEmail(voter.getEmail())) {
			throw new DupilicateResourceException("Voter with email "+voter.getEmail()+" already exists");
		}
		
		return voterRepo.save(voter);
	}
	
	public List<Voter> getAllVoters(){
		return voterRepo.findAll();
	}
	
	public Voter getVoterById(int id) throws ResourceNotFoundException {
		Voter voter=voterRepo.findById(id).orElse(null);
		if(voter==null) {
			throw new ResourceNotFoundException("Resource not found with id: "+id);
		}
		return voter;
	}
	
	public Voter updateVoter(int id,Voter voter) throws ResourceNotFoundException {
		Voter voterObj=voterRepo.findById(id).orElse(null);
		if(voter==null) {
			throw new ResourceNotFoundException("Resource not found with id: "+id);
		}
		if(voter.getName()!=null) voterObj.setName(voter.getName());
		if(voter.getEmail()!=null) voterObj.setEmail(voter.getEmail());
		if(voter.isHasVoted()) voterObj.setHasVoted(true);
		return voterRepo.save(voterObj);
	}
	
	
	@Transactional
	public void deleteVoter(int id) throws ResourceNotFoundException {
		Voter voter=voterRepo.findById(id).orElse(null);
		if(voter==null) {
			throw new ResourceNotFoundException("Cannot delete voter with id: "+id+" as it doesnot exists");
		}
		Vote vote=voter.getVote();
		if(vote!=null) {
			Candidate candidate=vote.getCandidate();
			candidate.setVoteCount(candidate.getVoteCount()-1);
			candidateRepo.save(candidate);
		}
		voterRepo.delete(voter);
	}
}
