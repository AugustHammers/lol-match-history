package com.harryaugie.lol_match_history.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.harryaugie.lol_match_history.model.Game;
import com.harryaugie.lol_match_history.service.GameService;

@Controller
public class GameController {

  private final GameService gameService;

  public GameController(GameService gameService) {
    this.gameService = gameService;
  }

  @GetMapping("/")
  public String getGames(Model model) {
    List<Game> games = gameService.findAll();
    model.addAttribute("games", games);
    return "games";
  }
}
