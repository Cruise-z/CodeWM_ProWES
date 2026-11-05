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

Game::Game() : snake_(Position(5, 5)), 
               food_(), 
               map_(10, 10), 
               rules_(),
               is_running_(false) {}

void Game::Run() {
  is_running_ = true;
  
  // Simple game loop
  while (is_running_) {
    // Move the snake
    snake_.Move(Direction::kUp);
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      is_running_ = false;
      break;
    }
    
    // Check if food is consumed
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      snake_.Grow();
      food_.Consume();
      // Generate new food
      food_.Generate(map_);
    }
    
    // Update game state
    rules_.UpdateGameState(&snake_, &food_, map_);
    
    // Draw the map
    map_.Draw();
    
    // Simple delay for demonstration purposes
    // In a real implementation, this might be replaced with proper game timing
    std::cout << "Snake position: (" << snake_.GetHeadPosition().x << ", " 
              << snake_.GetHeadPosition().y << ")\n";
    
    // Break after a few iterations for demo purposes
    static int count = 0;
    if (++count > 5) {
      is_running_ = false;
    }
  }
}