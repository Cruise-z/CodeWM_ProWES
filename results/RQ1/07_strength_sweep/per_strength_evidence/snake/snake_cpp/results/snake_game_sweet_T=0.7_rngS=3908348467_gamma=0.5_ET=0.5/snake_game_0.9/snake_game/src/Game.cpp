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

#include "Game.h"
#include <iostream>

Game::Game()
    : snake_(),
      food_(),
      map_(),
      rules_() {}

void Game::Run() {
  // Initialize game state
  food_.Generate();
  
  // Main game loop
  while (true) {
    // Draw the current game state
    map_.Draw();
    snake_.GetPosition(); // Access snake position to ensure it's updated
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      std::cout << "Game Over! Snake hit the wall or itself." << std::endl;
      break;
    }
    
    // Check if food is consumed
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      snake_.Grow();
      food_.Generate();
    }
    
    // Move the snake
    snake_.Move(Direction::RIGHT); // Default movement, in a real game this would be controlled by input
    
    // Simple delay to control game speed (for demonstration purposes)
    // In a real implementation, this would be replaced with proper timing
    // For now, we'll just continue the loop without delay
  }
}