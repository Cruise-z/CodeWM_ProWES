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

/// @file src/GameEngine.cpp
/// @brief Implementation of the GameEngine class that orchestrates the TankGame.

#include "GameEngine.h"

/// @brief Constructs a new GameEngine instance.
GameEngine::GameEngine() {}

/// @brief Runs the main game loop.
void GameEngine::run() {
  // In a more complete implementation, this would contain the main game loop
  // that handles input, updates game state, and renders the game
  // For this simplified version, we just perform basic operations
  // to demonstrate the orchestration of game components
  
  // Move the tank
  tank_.move(1.0f, 1.0f);
  
  // Fire a projectile
  auto projectile = tank_.fire();
  
  // Move the projectile
  projectile.move();
  
  // Check for collisions
  if (projectile.check_collision(tank_)) {
    score_.update(100);
  }
}