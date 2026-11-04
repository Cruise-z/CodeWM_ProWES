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
  // Initialize the game state
  std::cout << "Starting TankGame..." << std::endl;
  
  // Example game loop - in a real implementation this would contain
  // actual game logic, input handling, rendering, etc.
  // For this simplified version, we just demonstrate the orchestration
  // between components.
  
  // Move the tank
  tank_.move(10, 0);
  std::cout << "Tank moved to (" << tank_.get_x() << ", " << tank_.get_y() << ")" << std::endl;
  
  // Fire a projectile
  Projectile projectile = tank_.fire();
  std::cout << "Projectile fired from tank at (" << projectile.get_x() << ", " << projectile.get_y() << ")" << std::endl;
  
  // Move the projectile
  projectile.move();
  std::cout << "Projectile moved to (" << projectile.get_x() << ", " << projectile.get_y() << ")" << std::endl;
  
  // Check for collision (simplified example)
  bool collision = projectile.check_collision(150, 0, 10);
  std::cout << "Collision detected: " << (collision ? "Yes" : "No") << std::endl;
  
  // Update score if collision occurred
  if (collision) {
    score_.update();
    std::cout << "Score updated. Current score: " << score_.get_score() << std::endl;
  }
  
  std::cout << "TankGame ended." << std::endl;
}