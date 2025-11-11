package com.project.voteapp.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.voteapp.dto.ElectionResultRequestDTO;
import com.project.voteapp.dto.ElectionResultResponseDTO;
import com.project.voteapp.entity.ElectionResult;
import com.project.voteapp.exception.ResourceNotFoundException;
import com.project.voteapp.service.ElectionResultService;

@RestController
@RequestMapping("/api/election-result")
public class ElectionResultController {
	
	@Autowired
	private ElectionResultService electionResultService;
	
	@GetMapping("/allresult")
	public ResponseEntity<List<ElectionResultResponseDTO>> getAllElectionResults(){
		List<ElectionResult> elections=electionResultService.getAllResults();
		List<ElectionResultResponseDTO> result=new ArrayList<ElectionResultResponseDTO>();
		for(ElectionResult election: elections) {
			ElectionResultResponseDTO electionResultResponseDTO = new ElectionResultResponseDTO(election.getElectionName(),election.getCandidateId(),election.getTotalVotes(),election.getWinnerId().getVoteCount());
			result.add(electionResultResponseDTO);
		}
		return new ResponseEntity<>(result,HttpStatus.OK);
	}
	
	@PostMapping("/declare")
	public ResponseEntity<ElectionResultResponseDTO> declareResult(@RequestBody ElectionResultRequestDTO electionResultRequestDTO) throws ResourceNotFoundException{
		ElectionResult elections=electionResultService.declareElectionResult(electionResultRequestDTO.getElectionName());
		ElectionResultResponseDTO electionResultResponseDTO = new ElectionResultResponseDTO(elections.getElectionName(),elections.getCandidateId(),elections.getTotalVotes(),elections.getWinnerId().getVoteCount());
		return new ResponseEntity<>(electionResultResponseDTO,HttpStatus.CREATED);
	}
}
