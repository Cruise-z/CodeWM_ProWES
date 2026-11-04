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

Game::Game() : snake_(Position{5, 5}), 
               food_(Position{8, 8}), 
               map_(10, 10), 
               rules_(),
               is_running_(false) {}

void Game::Run() {
  is_running_ = true;
  
  // Simple game loop
  while (is_running_) {
    // Draw the current state of the game
    map_.Draw();
    
    // Move the snake
    snake_.Move(Direction::kUp);
    
    // Generate new food if needed
    if (!food_.IsAlive()) {
      food_.Generate(map_);
    }
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      std::cout << "Game Over! Snake collided with itself or boundaries." << std::endl;
      is_running_ = false;
      break;
    }
    
    // Check if snake ate the food
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      snake_.Grow();
      food_.Consume();
    }
    
    // Update game state
    rules_.UpdateGameState(&snake_, &food_, map_);
    
    // Brief pause for visualization
    // In a real implementation, this might be replaced with a proper game loop timing mechanism
    // For now, we'll just print a message
    std::cout << "Snake size: " << snake_.GetSize() << std::endl;
    
    // Break condition for demonstration purposes
    // In a real implementation, this would likely be replaced by input handling
    if (snake_.GetSize() > 5) {
      std::cout << "Game completed successfully!" << std::endl;
      is_running_ = false;
    }
  }
}