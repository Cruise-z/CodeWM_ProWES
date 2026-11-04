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
#include <iostream>

Game::Game()
    : player1_(), player2_(), rules_(), game_started_(false) {}

Game::~Game() = default;

void Game::start_game() {
  if (game_started_) {
    return;
  }
  
  game_started_ = true;
  std::cout << "Game started!" << std::endl;
  
  // Example gameplay: player1 places marks at positions 0, 1, 2
  player1_.place_mark(0);
  player1_.place_mark(1);
  player1_.place_mark(2);
  
  // Example gameplay: player2 places marks at positions 3, 4, 5
  player2_.place_mark(3);
  player2_.place_mark(4);
  player2_.place_mark(5);
  
  // Check for win condition
  if (rules_.check_win()) {
    std::cout << "We have a winner!" << std::endl;
  } else {
    std::cout << "No winner yet." << std::endl;
  }
}

void Game::end_game() {
  if (!game_started_) {
    return;
  }
  
  game_started_ = false;
  std::cout << "Game ended!" << std::endl;
}