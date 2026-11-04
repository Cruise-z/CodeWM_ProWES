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
/// Initializes the game entities with default values.
GameEngine::GameEngine()
    : tank_(100, 100), projectile_(50, 50, 10, 10), score_() {}

/// @brief Runs the main game loop.
/// This method orchestrates the game flow by moving the tank,
/// firing the projectile, and checking for collisions.
void GameEngine::run() {
  // Move the tank
  tank_.move(10, 10);

  // Fire the projectile (in a real game, this might be triggered by user input)
  // For this simplified version, we'll just create a new projectile
  // and immediately move it and check for collision

  // Move the projectile
  projectile_.move();

  // Check for collision between projectile and tank
  if (projectile_.check_collision(tank_)) {
    // Update score if collision occurs
    score_.update();
  }
}