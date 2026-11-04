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

// Constructor implementation
Game::Game() = default;

// Destructor implementation
Game::~Game() = default;

// Run the game loop
void Game::run() {
  // In a real implementation, this would contain the main game loop
  // For now, we'll just demonstrate that the components can be used
  std::cout << "Starting game...\n";
  
  // Example usage of the components
  bird_.flap();
  bird_.fall();
  pipe_.move();
  pipe_.generate();
  score_.update();
  
  std::cout << "Current score: " << score_.get_score() << "\n";
  std::cout << "Game ended.\n";
}