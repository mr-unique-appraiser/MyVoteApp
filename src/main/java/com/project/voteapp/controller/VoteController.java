package com.project.voteapp.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.voteapp.dto.VoteRequestDTO;
import com.project.voteapp.dto.VoteResponseDTO;
import com.project.voteapp.entity.Vote;
import com.project.voteapp.exception.ResourceNotFoundException;
import com.project.voteapp.exception.VoteNotAllowedException;
import com.project.voteapp.service.VoteService;

@RestController
@RequestMapping("/api/votes")
public class VoteController {

	@Autowired
	private VoteService voteService;
	@Autowired
	private ApplicationContext context;
	
	@PostMapping("/cast")
	public ResponseEntity<VoteResponseDTO> registerVote(@RequestBody VoteRequestDTO voteRequestDTO) throws ResourceNotFoundException, VoteNotAllowedException{
		Vote vote=voteService.registerVote(voteRequestDTO.getVoterId(),voteRequestDTO.getCandidateId());
		VoteResponseDTO voteResponseDTO=context.getBean(VoteResponseDTO.class);
		voteResponseDTO.setMessage("Voted successfully");
		voteResponseDTO.setCandidateId(vote.getCandidateId());
		voteResponseDTO.setVoterId(vote.getVoterId());
		voteResponseDTO.setSuccess(true);
		return new ResponseEntity<>(voteResponseDTO,HttpStatus.CREATED);
	}
	
	@GetMapping()
	public ResponseEntity<List<VoteResponseDTO>> getALlVotes(){
		List<Vote> votes=voteService.getAllVotes();
		List<VoteResponseDTO> voterResponseDTOs=new ArrayList<VoteResponseDTO>();
		for(Vote vote:votes) {
			voterResponseDTOs.add(new VoteResponseDTO("Voted Succesfully", true, vote.getVoterId(),vote.getCandidateId()));
		}
		return new ResponseEntity<>(voterResponseDTOs,HttpStatus.OK);
	}
}
