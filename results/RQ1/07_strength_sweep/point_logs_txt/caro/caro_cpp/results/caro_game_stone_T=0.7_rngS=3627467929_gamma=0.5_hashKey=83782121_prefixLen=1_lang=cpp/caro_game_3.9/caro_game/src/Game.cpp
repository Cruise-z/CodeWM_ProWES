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

// Constructor initializes the game state
Game::Game() : game_active_(true) {
  // Game starts active
}

// Destructor
Game::~Game() = default;

// Starts the game
void Game::start_game() {
  // In a more complex implementation, this might involve initializing
  // game state, resetting board, etc.
  // For now, we just ensure the game is active
  game_active_ = true;
}

// Ends the game
void Game::end_game() {
  // In a more complex implementation, this might involve cleaning up
  // resources, saving state, etc.
  // For now, we just mark the game as inactive
  game_active_ = false;
}