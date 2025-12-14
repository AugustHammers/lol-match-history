package com.harryaugie.lol_match_history.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.harryaugie.lol_match_history.model.Game;

public interface GameRepository extends JpaRepository<Game, Long> {
}