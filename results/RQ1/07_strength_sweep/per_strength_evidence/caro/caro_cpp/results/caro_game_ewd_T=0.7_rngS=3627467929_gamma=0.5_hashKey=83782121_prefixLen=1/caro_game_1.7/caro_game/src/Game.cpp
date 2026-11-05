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
  // Players and rules are initialized by their default constructors
}

Game::~Game() {
  // Destructor
}

void Game::start_game() {
  // Starts the game by initializing players and rules
  std::cout << "Starting Tic-Tac-Toe game..." << std::endl;
  is_running_ = true;
  
  // In a more complete implementation, this would initialize the game state
  // and potentially start the game loop
}

void Game::end_game() {
  // Ends the game and cleans up resources
  std::cout << "Ending Tic-Tac-Toe game..." << std::endl;
  is_running_ = false;
}