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

// Constructor initializes the game with two players and rules
Game::Game() : player1_(), player2_(), rules_(), game_started_(false) {}

// Destructor
Game::~Game() = default;

// Start the game
void Game::start_game() {
  game_started_ = true;
  // In a real implementation, this might initialize the board or perform other setup tasks
}

// End the game
void Game::end_game() {
  game_started_ = false;
  // In a real implementation, this might clean up resources or perform other teardown tasks
}