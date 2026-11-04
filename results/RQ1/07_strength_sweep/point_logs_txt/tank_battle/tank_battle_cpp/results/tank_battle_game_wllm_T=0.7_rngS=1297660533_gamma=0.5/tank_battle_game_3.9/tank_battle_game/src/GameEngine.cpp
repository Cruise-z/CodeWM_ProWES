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
/// @brief Implementation of the Game Engine that orchestrates the tank game.

#include "GameEngine.h"

/// @brief Constructs a new GameEngine instance.
GameEngine::GameEngine() {}

/// @brief Runs the main game loop.
void GameEngine::run() {
  // Move the tank
  tank_.move(10, 10);
  
  // Fire a projectile from the tank
  Projectile projectile = tank_.fire();
  
  // Move the projectile
  projectile.move();
  
  // Check for collision with a target
  int target_x = 5;
  int target_y = 0;
  if (projectile.check_collision(target_x, target_y)) {
    // Update score when collision occurs
    score_.update(10);
  }
}