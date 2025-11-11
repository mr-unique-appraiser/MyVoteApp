package com.project.voteapp.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ElectionResultResponseDTO {
	private String electionName;
	private int winnerId;
	private int totalVotes;
	private int winnerVotes;
}
