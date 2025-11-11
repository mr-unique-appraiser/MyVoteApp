package com.project.voteapp.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ElectionResult {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	private String electionName;
	@OneToOne
	@JoinColumn(name="winner_id")
	@JsonIgnore
	private Candidate winnerId;
	private int totalVotes;
	
	@JsonProperty("candidateId")
	public int getCandidateId() {
		return winnerId!=null?winnerId.getId():null;
	}
	
	@JsonProperty("candidateName")
	public String getCandidateName() {
		return winnerId!=null? winnerId.getName():null;
	}
}
