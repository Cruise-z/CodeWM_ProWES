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
GameEngine::GameEngine() = default;

/// @brief Runs the main game loop.
void GameEngine::run() {
  // Initialize the game state
  tank_.move(0, 0);
  
  // Simulate a simple game loop
  // In a real implementation, this would contain actual game loop logic
  // with updates, rendering, input handling, etc.
  
  // For this simplified version, we'll just demonstrate the interaction
  // between components as described in the test
  
  // Fire a projectile from the tank
  projectile_ = tank_.fire(10, 10);
  
  // Move the projectile
  projectile_.move();
  
  // Check for collision (this would normally happen in a more complex game loop)
  if (projectile_.check_collision(tank_)) {
    score_.update(1);
  }
}