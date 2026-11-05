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

Game::Game() : is_running_(true) {}

void Game::Run() {
  // Initialize the game components
  snake_.SetPosition({10, 10});
  food_.Generate(map_);
  
  while (is_running_) {
    // Draw the current state of the game
    map_.Draw(snake_, food_);
    
    // Move the snake
    snake_.Move(Direction::RIGHT);
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      is_running_ = false;
      break;
    }
    
    // Check if food is consumed
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      // Grow the snake
      snake_.Grow();
      
      // Generate new food
      food_.Generate(map_);
    }
    
    // Update game state
    rules_.UpdateGameState(&snake_, &food_, &map_);
    
    // Simple delay to make the game visible
    // In a real implementation, this might be replaced with a proper game loop timing mechanism
    std::cout << "\nPress Enter to continue...\n";
    std::cin.get();
  }
}