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
#include "Player.h"
#include "Rules.h"
#include <iostream>

// Constructor initializes the game components
Game::Game() {}

// Destructor
Game::~Game() {}

// Starts the game by initializing players and rules
void Game::start_game() {
  std::cout << "Game started.\n";
  // In a more complete implementation, this might initialize the board
  // and set up the game state
}

// Ends the game
void Game::end_game() {
  std::cout << "Game ended.\n";
  // In a more complete implementation, this might clean up resources
  // and display final results
}