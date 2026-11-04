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
/// @brief Implementation of the Flappy Bird game orchestration.

#include "Game.h"

/// @brief Constructs a new Game instance.
Game::Game() {}

/// @brief Runs the main game loop.
void Game::run() {
  // In a real implementation, this would contain the main game loop
  // For now, we'll just call the individual components to demonstrate
  // the orchestration works as expected
  
  // Example of orchestration: flap the bird, move the pipe, update the score
  bird_.flap();
  pipe_.move();
  score_.update();
}