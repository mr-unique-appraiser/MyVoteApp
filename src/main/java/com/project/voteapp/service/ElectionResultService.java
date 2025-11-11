package com.project.voteapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.voteapp.entity.Candidate;
import com.project.voteapp.entity.ElectionResult;
import com.project.voteapp.exception.ResourceNotFoundException;
import com.project.voteapp.repository.CandidateRepo;
import com.project.voteapp.repository.ElectionResultRepo;
import com.project.voteapp.repository.VoteRepo;

@Service
public class ElectionResultService {
	
	@Autowired
	private ElectionResultRepo electionResultRepo;
	@Autowired
	private CandidateRepo candidateRepo;
	@Autowired
	private VoteRepo voteRepo;
	public ElectionResult declareElectionResult(String electionName) throws ResourceNotFoundException {
		ElectionResult election=electionResultRepo.findByElectionName(electionName);
		if(election!=null) {
			return election;
		}
		if(voteRepo.count()==0) {
			throw new IllegalStateException("Election cannot be declared as there aare no votes casted");
		}
		List<Candidate> allCandidates=candidateRepo.findAllByOrderByVoteCountDesc();
		if(allCandidates.isEmpty()) {
			throw new ResourceNotFoundException("Resource not found");
		}
		int totalVotes=0;
		Candidate winner=allCandidates.get(0);
		for(Candidate cand:allCandidates) {
			totalVotes+=cand.getVoteCount();
		}
		ElectionResult result=new ElectionResult();
		result.setElectionName(electionName);
		result.setTotalVotes(totalVotes);
		result.setWinnerId(winner);
		return electionResultRepo.save(result);
	}
	
	public List<ElectionResult> getAllResults(){
		return electionResultRepo.findAll();
	}
}
