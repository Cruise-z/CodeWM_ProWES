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
    : player1_(), player2_(), rules_(), board_() {
  // Initialize board to all zeros (empty positions)
  for (int& cell : board_) {
    cell = 0;
  }
}

void Game::start_game() {
  std::cout << "Starting Tic Tac Toe game...\n";
  
  // Example gameplay loop
  // In a full implementation, this would handle turns and game flow
  // For now, we'll demonstrate the basic structure
  player1_.place_mark(0);
  player1_.place_mark(1);
  player2_.place_mark(4);
  
  // Check for win condition
  if (rules_.check_win(board_)) {
    std::cout << "We have a winner!\n";
  } else {
    std::cout << "Game continues...\n";
  }
}

void Game::end_game() {
  std::cout << "Ending Tic Tac Toe game.\n";
}