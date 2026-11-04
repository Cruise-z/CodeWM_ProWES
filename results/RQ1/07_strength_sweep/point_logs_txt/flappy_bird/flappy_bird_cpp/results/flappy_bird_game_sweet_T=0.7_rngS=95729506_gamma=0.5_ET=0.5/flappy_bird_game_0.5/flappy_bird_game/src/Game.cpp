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

/// @file Game.cpp
/// @brief Implementation file for the Game class that orchestrates the Flappy Bird game.

#include "Game.h"

/// @brief Constructs a new Game object.
Game::Game() = default;

/// @brief Runs the main game loop.
void Game::run() {
  // In a real implementation, this would contain the main game loop logic
  // For now, we'll just demonstrate the orchestration of the components
  
  // Example of how the game might orchestrate its components
  bird_.flap();
  pipe_.move();
  score_.update();
}