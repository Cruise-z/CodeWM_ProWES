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
#include <memory>

Game::Game() : player1_(nullptr), player2_(nullptr), rules_(nullptr) {
  // Initialize the game components
  player1_ = new Player(1);
  player2_ = new Player(2);
  rules_ = new Rules();
}

Game::~Game() {
  // Clean up dynamically allocated memory
  delete player1_;
  delete player2_;
  delete rules_;
}

void Game::start_game() {
  // In a more complete implementation, this would start the game loop
  // For now, we just ensure the components are initialized
}

void Game::end_game() {
  // In a more complete implementation, this would handle game cleanup
  // For now, we do nothing as cleanup happens in the destructor
}