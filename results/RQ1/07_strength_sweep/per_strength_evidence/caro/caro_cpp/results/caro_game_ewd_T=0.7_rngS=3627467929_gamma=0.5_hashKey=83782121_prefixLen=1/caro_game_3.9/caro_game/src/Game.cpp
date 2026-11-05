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

// Constructor initializes the game state
Game::Game() {
  // Initialize the board with zeros (empty cells)
  for (auto& row : board_) {
    for (auto& cell : row) {
      cell = 0;
    }
  }
}

// Starts the game by initializing players and rules
void Game::start_game() {
  std::cout << "Starting Tic-Tac-Toe game..." << std::endl;
  // In a more complex implementation, this could involve:
  // - Initializing game state
  // - Setting up player turns
  // - Displaying initial board
  // For now, we just print a message
}

// Ends the game
void Game::end_game() {
  std::cout << "Ending Tic-Tac-Toe game." << std::endl;
  // In a more complex implementation, this could involve:
  // - Displaying final board
  // - Announcing winner
  // - Cleaning up resources
  // For now, we just print a message
}