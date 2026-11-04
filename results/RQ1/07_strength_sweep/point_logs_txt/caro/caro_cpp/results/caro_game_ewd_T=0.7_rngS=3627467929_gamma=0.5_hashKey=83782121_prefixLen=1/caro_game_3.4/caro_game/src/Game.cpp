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
Game::Game() : game_started_(false) {
}

// Destructor
Game::~Game() {
}

// Starts the game by initializing players and rules
void Game::start_game() {
  game_started_ = true;
  // Game initialization logic can be added here if needed
}

// Ends the game
void Game::end_game() {
  game_started_ = false;
  // Game cleanup logic can be added here if needed
}