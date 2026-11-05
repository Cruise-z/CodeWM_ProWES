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

Game::Game() : is_running_(false) {}

void Game::Run() {
  is_running_ = true;
  
  // Initialize game components
  food_.Generate(map_);
  
  while (is_running_) {
    // In a real implementation, this would involve:
    // 1. Handling user input
    // 2. Updating game state
    // 3. Drawing the game
    // 4. Checking game rules
    
    // For this basic implementation, we'll just demonstrate the component usage
    
    // Move the snake
    // Note: In a real implementation, this would read from input
    snake_.Move(Direction::kRight);
    
    // Check if snake ate food
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      snake_.Grow();
      food_.Consume();
      food_.Generate(map_);
    }
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      is_running_ = false;
    }
    
    // Draw the map
    map_.Draw();
    
    // Brief pause for demonstration purposes
    // In a real implementation, this would be replaced with proper game loop timing
    std::cout << "Snake length: " << snake_.GetLength() << std::endl;
    
    // Break after one iteration for simplicity
    break;
  }
}