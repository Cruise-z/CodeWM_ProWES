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
    : snake_(Point(5, 5), Direction::kRight),
      food_(map_),
      map_(10, 10),
      rules_(),
      is_running_(true) {
  // Initialize food position
  food_.Generate(map_);
}

void Game::Run() {
  while (is_running_) {
    // Draw the current game state
    map_.Draw(snake_, food_);
    
    // Move the snake
    snake_.Move();
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      std::cout << "Game Over! Snake collided with boundary or itself." << std::endl;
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
    rules_.UpdateGameState(snake_, food_, map_);
    
    // Simple delay for demonstration purposes
    // In a real implementation, this would be replaced with proper game loop timing
    #ifdef _WIN32
      Sleep(500);
    #else
      usleep(500000);
    #endif
  }
}