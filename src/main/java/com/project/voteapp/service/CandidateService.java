package com.project.voteapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.voteapp.entity.Candidate;
import com.project.voteapp.entity.Vote;
import com.project.voteapp.exception.DupilicateResourceException;
import com.project.voteapp.exception.ResourceNotFoundException;
import com.project.voteapp.repository.CandidateRepo;

@Service
public class CandidateService {

	@Autowired
	private CandidateRepo candidateRepo;
	public List<Candidate> getAllCandidates() {
		// TODO Auto-generated method stub
		List<Candidate> candidates=candidateRepo.findAll();
		return candidates;
	}

	public Candidate getCandidateById(int id) throws ResourceNotFoundException {
		// TODO Auto-generated method stub
		Candidate candidate=candidateRepo.findById(id).orElse(null);
		if(candidate==null) {
			throw new ResourceNotFoundException("Candidate with id "+id+" Doesnot exist");
		}
		return candidate;
	}

	public Candidate updateCandidate(int id, Candidate updatedCandidate) throws ResourceNotFoundException {
		// TODO Auto-generated method stub
		Candidate candidate=candidateRepo.findById(id).orElse(null);
		if(candidate==null) {
			throw new ResourceNotFoundException("Candidate with id: "+id+" doesnot exists");
		}
		if(updatedCandidate.getName()!=null) candidate.setName(updatedCandidate.getName());
		if(updatedCandidate.getPartyName()!=null) candidate.setPartyName(updatedCandidate.getPartyName());
		
		return candidateRepo.save(candidate);
	}

	public void deleteCandidate(int id) throws ResourceNotFoundException {
		// TODO Auto-generated method stub
		Candidate candidate=candidateRepo.findById(id).orElse(null);
		if(candidate==null) {
			throw new ResourceNotFoundException("Cannot delete candidate with given ID: "+id+" as there is no candidate with the id");
		}
		List<Vote> votes=candidate.getVotes();
		for(Vote v: votes) {
			v.setCandidate(null);
		}
		candidate.getVotes().clear();
		candidateRepo.delete(candidate);
	}

	public Candidate registerCandidate(Candidate candidate) throws DupilicateResourceException {
		// TODO Auto-generated method stub
		if(candidateRepo.existsByName(candidate.getName())) {
			throw new DupilicateResourceException("Already a candidate exists with the name : "+candidate.getName());
		}
		
		return candidateRepo.save(candidate);
	}

}
