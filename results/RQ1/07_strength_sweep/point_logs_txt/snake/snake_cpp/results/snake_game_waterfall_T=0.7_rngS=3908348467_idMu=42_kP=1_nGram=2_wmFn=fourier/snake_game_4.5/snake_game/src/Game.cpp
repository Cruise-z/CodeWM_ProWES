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
  // Game components are initialized through their constructors
  // Default initialization values are handled within each component
}

void Game::Run() {
  // Game loop
  while (is_running_) {
    // Process user input (not implemented in this basic version)
    
    // Update game state
    rules_.UpdateGameState(&snake_, &food_, map_);
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      is_running_ = false;
      break;
    }
    
    // Check if food was consumed
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      snake_.Grow();
      food_.Generate(map_);
    }
    
    // Draw the game state (visualization)
    map_.Draw();
    snake_.GetHeadPosition();  // Access head position for demonstration
    
    // Simple delay for demonstration purposes (not ideal for production)
    // In a real implementation, this would be replaced with proper game loop timing
    std::cout << "Game running... Press Enter to continue or 'q' to quit.\n";
    char input;
    std::cin.get(input);
    if (input == 'q') {
      is_running_ = false;
    }
  }
}