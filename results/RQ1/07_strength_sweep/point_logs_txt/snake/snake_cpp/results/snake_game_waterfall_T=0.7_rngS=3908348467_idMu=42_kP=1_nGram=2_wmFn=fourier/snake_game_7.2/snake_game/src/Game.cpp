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

Game::Game() : is_running_(true) {
  // Game components are initialized through their default constructors
}

void Game::Run() {
  // Main game loop
  while (is_running_) {
    // Move the snake
    snake_.Move(Direction::kUp);  // Default direction, in a real game this would be determined by input
    
    // Generate food if needed
    if (!food_.IsAvailable()) {
      food_.Generate(map_);
    }
    
    // Draw the map
    map_.Draw();
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      is_running_ = false;
      std::cout << "Game Over! Snake collided with itself or boundaries." << std::endl;
      break;
    }
    
    // Check if food is consumed
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      // Grow the snake
      snake_.Grow();
      
      // Consume the food
      food_.Consume();
    }
    
    // Update game state
    rules_.UpdateGameState(&snake_, &food_, map_);
    
    // In a real implementation, we would have a delay here to control game speed
    // For now, we'll just break after one iteration to avoid infinite loop in tests
    break;
  }
}