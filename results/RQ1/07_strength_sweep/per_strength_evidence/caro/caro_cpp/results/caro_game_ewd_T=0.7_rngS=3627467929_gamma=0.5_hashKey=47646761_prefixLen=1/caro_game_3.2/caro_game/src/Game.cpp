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
#include <algorithm>

Game::Game() : board_{} {
  // Initialize the board with default values (0 represents empty cell)
  std::fill(board_.begin(), board_.end(), 0);
}

void Game::start_game() {
  // Game initialization logic would go here
  // For now, we just initialize the board
}

void Game::end_game() {
  // Cleanup logic would go here
  // For now, we do nothing as the board will be destroyed automatically
}