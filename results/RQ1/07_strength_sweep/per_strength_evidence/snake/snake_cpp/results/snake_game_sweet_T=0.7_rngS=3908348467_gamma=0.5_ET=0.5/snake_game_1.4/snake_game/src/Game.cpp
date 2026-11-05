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
  // Generate initial food
  food_.Generate();
  
  // Main game loop
  while (true) {
    // Draw the current state
    map_.Draw();
    snake_.GetBody(); // Access body to ensure it's updated
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      std::cout << "Game Over! Snake collided with boundary or itself." << std::endl;
      break;
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      // Grow the snake
      snake_.Grow();
      
      // Generate new food
      food_.Generate();
    }
    
    // Move the snake
    snake_.Move(Direction::RIGHT); // Default movement, would be controlled by input in real implementation
    
    // Update game state
    rules_.UpdateGameState(snake_, food_, map_);
    
    // Brief pause to control game speed
    // In a real implementation, this would be replaced with proper timing
    // For now, just a simple delay
    for (volatile int i = 0; i < 1000000; ++i) {
      // Simple busy wait for demonstration
    }
  }
}