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
}

void Game::Run() {
  // Main game loop
  while (is_running_) {
    // Draw the current game state
    map_.Draw();
    
    // Update game state
    rules_.UpdateGameState(&snake_, &food_, &map_);
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      std::cout << "Game Over! Snake collided with itself or boundaries." << std::endl;
      is_running_ = false;
      break;
    }
    
    // Check if food is consumed
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      // Grow the snake when food is consumed
      snake_.Grow();
      
      // Generate new food
      food_.Generate(map_);
    }
    
    // Move the snake
    // In a real implementation, this would take user input or AI decision
    // For now, we'll just move it in a fixed direction
    snake_.Move(Direction::kRight);
    
    // Brief pause to make the game visible
    // In a real implementation, this might be replaced with proper timing
    // For now, we'll just add a small delay
    #ifdef _WIN32
      Sleep(100);
    #else
      usleep(100000);
    #endif
  }
}