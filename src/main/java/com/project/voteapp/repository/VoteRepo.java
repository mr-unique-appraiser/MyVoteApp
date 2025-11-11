package com.project.voteapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.project.voteapp.entity.Vote;

@Repository
public interface VoteRepo extends JpaRepository<Vote, Integer> {

}
