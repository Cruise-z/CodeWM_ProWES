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
GameEngine::GameEngine() {}

/// @brief Runs the main game loop.
void GameEngine::run() {
  // Initialize game state
  tank_.move(10, 10);  // Move tank initially
  projectile_ = Projectile(50, 50, 10, 10);  // Create projectile
  
  // Simple game loop for demonstration
  for (int i = 0; i < 5; ++i) {
    projectile_.move();  // Move projectile
    
    // Check for collision
    if (projectile_.check_collision(tank_)) {
      score_.update();  // Update score on collision
      break;  // Exit loop after collision for this demo
    }
    
    // In a real game, this would be replaced with actual game loop logic
    // and input handling
  }
}