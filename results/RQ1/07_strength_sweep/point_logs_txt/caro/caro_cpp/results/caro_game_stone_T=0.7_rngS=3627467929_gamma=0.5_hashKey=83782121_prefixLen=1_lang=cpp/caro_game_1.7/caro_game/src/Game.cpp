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

Game::Game() : is_running_(false) {
  // Constructor initializes the game state
}

Game::~Game() {
  // Destructor
}

void Game::start_game() {
  // Starts the game by initializing players and rules
  is_running_ = true;
  std::cout << "Game started." << std::endl;
  
  // Example of using player and rules
  player1_.place_mark(0);
  player2_.place_mark(1);
  
  // Check win condition
  if (rules_.check_win()) {
    std::cout << "We have a winner!" << std::endl;
  }
}

void Game::end_game() {
  // Ends the game
  is_running_ = false;
  std::cout << "Game ended." << std::endl;
}