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

#include "GameEngine.h"

/// @brief Constructs a new GameEngine instance.
GameEngine::GameEngine() {}

/// @brief Runs the main game loop.
/// This method orchestrates the game flow, including updating tank positions,
/// handling tank firing, moving projectiles, checking collisions, and updating
/// the score.
void GameEngine::run() {
  // Move the tank
  tank_.move();
  
  // Make the tank fire
  tank_.fire();
  
  // Move the projectile
  projectile_.move();
  
  // Check for collisions
  // For simplicity, we assume a fixed target position for collision testing
  const float target_x = 100.0f;
  const float target_y = 100.0f;
  const float target_radius = 10.0f;
  
  if (projectile_.check_collision(target_x, target_y, target_radius)) {
    // Update score when collision occurs
    score_.update();
  }
}