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

// Constructor initializes players and rules
// Also initializes the board to empty state
Game::Game() : player1_(), player2_(), rules_() {
  // Initialize 3x3 board with all zeros (empty positions)
  board_ = std::vector<std::vector<int>>(3, std::vector<int>(3, 0));
}

// Starts the game by initializing the board and starting the game loop
void Game::start_game() {
  std::cout << "Game started!" << std::endl;
  // In a full implementation, this would contain the main game loop
  // For now, we just print a message indicating the game has started
}

// Ends the game by cleaning up resources and displaying final results
void Game::end_game() {
  std::cout << "Game ended!" << std::endl;
  // In a full implementation, this would display final results
  // and potentially clean up resources
}