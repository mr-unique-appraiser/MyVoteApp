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

import com.project.voteapp.dto.VoterDTO;
import com.project.voteapp.entity.Voter;
import com.project.voteapp.exception.DupilicateResourceException;
import com.project.voteapp.exception.ResourceNotFoundException;
import com.project.voteapp.service.VoterService;

@RestController
@RequestMapping("/api/voters")
public class VoterController {
	
	@Autowired
	private VoterService voterService;
	
	@GetMapping("")
	public ResponseEntity<List<VoterDTO>> getAllVoters(){
		List<Voter> voters=voterService.getAllVoters();
		List<VoterDTO> voterDTOs=new ArrayList<VoterDTO>();
		for(Voter voter:voters) {
			voterDTOs.add(new VoterDTO(voter.getId(),voter.getName(),voter.getEmail(),voter.isHasVoted()));
		}
		return new ResponseEntity<>(voterDTOs,HttpStatus.OK);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<VoterDTO> getVoterById(@PathVariable int id) throws ResourceNotFoundException {
		Voter voter=voterService.getVoterById(id);
		VoterDTO voterDTO=new VoterDTO(voter.getId(),voter.getName(),voter.getEmail(),voter.isHasVoted());
		return new ResponseEntity<>(voterDTO,HttpStatus.OK);
	}
	
	@PostMapping("/register")
	public ResponseEntity<VoterDTO> register(@RequestBody Voter voter) throws DupilicateResourceException {
		Voter voter1=voterService.registerVoter(voter);
		VoterDTO voterDTO=new VoterDTO(voter1.getId(),voter1.getName(),voter1.getEmail(),voter1.isHasVoted());
		return new ResponseEntity<>(voterDTO,HttpStatus.CREATED);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<VoterDTO> updateVoter(@PathVariable int id,@RequestBody Voter voter) throws ResourceNotFoundException {
		Voter voter1=voterService.updateVoter(id, voter);
		VoterDTO voterDTO=new VoterDTO(voter1.getId(),voter1.getName(),voter1.getEmail(),voter1.isHasVoted());
		return new ResponseEntity<>(voterDTO,HttpStatus.OK);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteVoter(@PathVariable int id) throws ResourceNotFoundException {
		voterService.deleteVoter(id);
		return new ResponseEntity<>("Voter Deleted",HttpStatus.OK);
	}
}
