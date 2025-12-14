package com.harryaugie.lol_match_history.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.harryaugie.lol_match_history.model.Game;
import com.harryaugie.lol_match_history.repository.GameRepository;

@Service
public class GameService {

  private final GameRepository gameRepository;

  public GameService(GameRepository gameRepository) {
    this.gameRepository = gameRepository;
  }

  public List<Game> findAll() {
    return gameRepository.findAll();
  }
}
