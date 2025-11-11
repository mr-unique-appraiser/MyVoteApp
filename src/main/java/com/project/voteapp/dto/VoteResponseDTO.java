package com.project.voteapp.dto;

import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Component
public class VoteResponseDTO {
	private String message;
	private boolean success;
	private Integer voterId;
	private Integer candidateId;
}
