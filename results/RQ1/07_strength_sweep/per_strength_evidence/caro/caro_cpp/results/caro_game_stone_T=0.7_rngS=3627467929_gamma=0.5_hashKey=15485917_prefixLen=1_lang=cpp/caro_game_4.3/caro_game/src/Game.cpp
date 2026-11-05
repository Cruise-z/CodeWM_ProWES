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

Game::Game() : player1_(), player2_(), rules_(), board_() {
  // Initialize the board with zeros (empty positions)
  for (auto& cell : board_) {
    cell = 0;
  }
}

void Game::start_game() {
  std::cout << "Starting Tic Tac Toe game..." << std::endl;
  
  // In a real implementation, this would contain game loop logic
  // For now, we just simulate the basic flow
  player1_.place_mark(0);  // Player 1 places mark at position 0
  player2_.place_mark(4);  // Player 2 places mark at position 4
  
  // Check for win condition
  if (rules_.check_win(board_)) {
    std::cout << "We have a winner!" << std::endl;
  } else {
    std::cout << "No winner yet." << std::endl;
  }
}

void Game::end_game() {
  std::cout << "Ending Tic Tac Toe game." << std::endl;
}