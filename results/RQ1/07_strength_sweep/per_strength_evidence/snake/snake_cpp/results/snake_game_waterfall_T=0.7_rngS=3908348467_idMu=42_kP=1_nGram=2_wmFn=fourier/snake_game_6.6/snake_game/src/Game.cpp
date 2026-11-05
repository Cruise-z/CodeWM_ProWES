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
    // Process input (in a real implementation, this would come from user input)
    // For now, we'll just move the snake in a fixed direction
    snake_.Move(Direction::kRight);
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      is_running_ = false;
      break;
    }
    
    // Check if snake ate food
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      snake_.Grow();
      food_.Consume();
      food_.Generate(map_);
    }
    
    // Update game state
    rules_.UpdateGameState(&snake_, &food_, map_);
    
    // Draw the current state (for visualization purposes)
    map_.Draw();
    std::cout << "Snake length: " << snake_.GetLength() << std::endl;
    
    // Simple delay to visualize the game loop
    // In a real implementation, this would be replaced with proper timing
    // For testing purposes, we'll just run a few iterations
    static int iteration = 0;
    if (++iteration >= 10) {
      is_running_ = false;
    }
  }
}