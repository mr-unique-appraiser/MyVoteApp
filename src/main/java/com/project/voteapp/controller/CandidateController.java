package com.project.voteapp.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.voteapp.dto.CandidateDTO;
import com.project.voteapp.entity.Candidate;
import com.project.voteapp.exception.DupilicateResourceException;
import com.project.voteapp.exception.ResourceNotFoundException;
import com.project.voteapp.service.CandidateService;

@RestController
@RequestMapping("/api/candidates")
public class CandidateController {

	@Autowired
	private CandidateService candidateService;
	
	@PostMapping("/register")
	public ResponseEntity<CandidateDTO> registerCandidate(@RequestBody Candidate candidate) throws DupilicateResourceException{
		Candidate candidateTemp=candidateService.registerCandidate(candidate);
		CandidateDTO candidateDTO = new CandidateDTO(candidateTemp.getId(),candidateTemp.getName(),candidateTemp.getPartyName(),candidateTemp.getVoteCount());
		return new ResponseEntity<>(candidateDTO,HttpStatus.OK);
	}
	
	@GetMapping()
	public ResponseEntity<List<CandidateDTO>> getAllCandidates(){
		List<Candidate> candidates=candidateService.getAllCandidates();
		List<CandidateDTO> candidateDTOs=new ArrayList<CandidateDTO>();
		for(Candidate candidate: candidates) {
			candidateDTOs.add(new CandidateDTO(candidate.getId(),candidate.getName(),candidate.getPartyName(),candidate.getVoteCount()));
		}
		return new ResponseEntity<>(candidateDTOs,HttpStatus.OK);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<CandidateDTO> getCandidateById(@PathVariable int id) throws ResourceNotFoundException{
		Candidate candidate=candidateService.getCandidateById(id);
		CandidateDTO candidateDTO=new CandidateDTO(candidate.getId(), candidate.getName(), candidate.getPartyName(), candidate.getVoteCount());
		return new ResponseEntity<>(candidateDTO,HttpStatus.OK);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<CandidateDTO> updateCandidate(@PathVariable int id, @RequestBody Candidate updatedCandidate) throws ResourceNotFoundException{
		Candidate candidate=candidateService.updateCandidate(id,updatedCandidate);
		CandidateDTO candidateDTO=new CandidateDTO(candidate.getId(), candidate.getName(), candidate.getPartyName(), candidate.getVoteCount());
		return new ResponseEntity<>(candidateDTO,HttpStatus.OK);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteCandidate(@PathVariable int id) throws ResourceNotFoundException{
		candidateService.deleteCandidate(id);
		return new ResponseEntity<>("Candidate Deleted with Id: "+id,HttpStatus.OK);
	}
}
