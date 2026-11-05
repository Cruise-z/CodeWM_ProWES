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
/// @brief Implementation of the GameEngine class that orchestrates the tank game.

#include "GameEngine.h"
#include <iostream>

/// @brief Constructs a new GameEngine instance.
GameEngine::GameEngine() {}

/// @brief Runs the main game loop.
void GameEngine::run() {
  // In a real implementation, this would contain the game loop logic
  // For this exercise, we'll just simulate a simple interaction
  
  // Move the tank
  tank_.move(5.0f, 3.0f);
  
  // Fire a projectile
  projectile_ = tank_.fire();
  
  // Move the projectile
  if (projectile_) {
    projectile_->move();
    
    // Check for collision with a dummy tank at position (10, 10)
    Tank dummy_tank(10.0f, 10.0f);
    if (projectile_->check_collision(dummy_tank)) {
      score_.update(1);
    }
  }
}