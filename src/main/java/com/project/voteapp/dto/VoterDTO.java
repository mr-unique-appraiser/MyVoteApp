package com.project.voteapp.dto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class VoterDTO {

	private int id;
	private String name;
	private String email;
	private boolean hasVoted;
}
