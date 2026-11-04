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
#include <iostream>

/// @brief Constructs a new GameEngine instance.
GameEngine::GameEngine() = default;

/// @brief Runs the main game loop.
void GameEngine::run() {
  // Initialize game state
  std::cout << "Starting TankGame..." << std::endl;
  
  // Move the tank
  tank_.move();
  
  // Fire a projectile
  if (tank_.fire()) {
    // Move the projectile
    projectile_.move();
    
    // Check for collision with a target (simplified for this example)
    // In a real implementation, this would involve actual target positions
    const int32_t target_x = 100;
    const int32_t target_y = 100;
    
    if (projectile_.check_collision(target_x, target_y)) {
      // Update score if collision occurs
      score_.update(100);
      std::cout << "Hit! Score: " << score_.get_score() << std::endl;
    }
  }
  
  std::cout << "Game round completed." << std::endl;
}