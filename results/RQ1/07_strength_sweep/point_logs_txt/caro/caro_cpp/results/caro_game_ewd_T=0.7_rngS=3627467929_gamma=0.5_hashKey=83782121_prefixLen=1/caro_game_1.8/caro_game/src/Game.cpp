/*
 * Copyright 2023 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

#include "Game.h"
#include "Player.h"
#include "Rules.h"
#include <iostream>

Game::Game() : player1_(), player2_(), rules_(), is_running_(false) {}

Game::~Game() = default;

void Game::start_game() {
  is_running_ = true;
  std::cout << "Game started." << std::endl;
  
  // Example gameplay loop - in a real implementation, this would be more complex
  // and involve player input, board updates, and win/draw checks
  player1_.place_mark(0);  // Player 1 places mark at position 0
  player2_.place_mark(1);  // Player 2 places mark at position 1
  rules_.place_mark(player1_, 0);  // Update rules with player 1's move
  rules_.place_mark(player2_, 1);  // Update rules with player 2's move
  
  // Check for win condition
  if (rules_.check_win()) {
    std::cout << "We have a winner!" << std::endl;
  } else if (rules_.check_draw()) {
    std::cout << "It's a draw!" << std::endl;
  }
}

void Game::end_game() {
  is_running_ = false;
  std::cout << "Game ended." << std::endl;
}