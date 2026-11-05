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
      rules_() {
  // Initialize game components with default values
  // Food is generated at the start of the game
  food_.generate(map_);
}

void Game::run() {
  // Main game loop
  while (rules_.is_running_) {
    // In a real implementation, this would:
    // 1. Handle user input
    // 2. Update game state
    // 3. Render the game
    // 4. Check for game over conditions
    
    // For now, we'll just demonstrate the orchestration
    // Move the snake
    snake_.move(1, 0);  // Move right for demonstration
    
    // Check for food consumption
    if (rules_.checkFoodConsumption(snake_, food_)) {
      // Grow the snake
      snake_.grow();
      
      // Consume the food
      food_.consume();
      
      // Generate new food
      food_.generate(map_);
    }
    
    // Check for collisions
    if (rules_.checkCollision(snake_, map_)) {
      // End the game
      rules_.is_running_ = false;
      std::cout << "Game Over!" << std::endl;
      break;
    }
    
    // For demonstration purposes, we'll break after a few iterations
    // In a real game, this would continue until game over
    static int iteration = 0;
    if (++iteration > 10) {
      break;
    }
  }
}