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
/// @brief Implementation file for the GameEngine class.
/// This file contains the implementation of the main game orchestration logic.

#include "GameEngine.h"

/// @brief Constructs a new GameEngine instance.
/// Initializes all game entities.
GameEngine::GameEngine() = default;

/// @brief Runs the main game loop.
/// This method orchestrates the game lifecycle by calling the appropriate
/// methods on the game entities in the correct order.
void GameEngine::run() {
  // Move the tank
  tank_.move();
  
  // Fire a projectile from the tank
  tank_.fire();
  
  // Move the projectile
  projectile_.move();
  
  // Check for collisions
  projectile_.check_collision();
  
  // Update the score (typically when a tank is destroyed)
  score_.update();
}