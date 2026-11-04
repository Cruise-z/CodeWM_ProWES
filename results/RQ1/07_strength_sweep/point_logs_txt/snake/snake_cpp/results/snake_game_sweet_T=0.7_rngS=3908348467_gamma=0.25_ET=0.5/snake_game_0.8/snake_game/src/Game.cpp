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

Game::Game() = default;

void Game::Run() {
  // Main game loop
  while (true) {
    // Move the snake
    snake_.Move(Direction::RIGHT);  // Default movement, would be controlled by input in a real game
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      std::cout << "Game Over! Snake collided." << std::endl;
      break;
    }
    
    // Check if food is consumed
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      // Grow the snake
      snake_.Grow();
      
      // Generate new food
      food_.Generate();
    }
    
    // Update game state
    if (!rules_.UpdateGameState(snake_, food_, map_)) {
      std::cout << "Game Over!" << std::endl;
      break;
    }
    
    // Draw the map
    map_.Draw();
    
    // Brief pause to control game speed
    // In a real implementation, this would be replaced with proper timing
    // For now, we'll just break after one iteration for testing purposes
    break;
  }
}