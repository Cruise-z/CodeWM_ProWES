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
#include <chrono>
#include <thread>

Game::Game() : is_running_(false) {}

void Game::Run() {
  is_running_ = true;
  
  // Initialize game components
  food_.Generate(map_, snake_);
  
  while (is_running_) {
    // Clear screen (platform-specific)
    #ifdef _WIN32
      system("cls");
    #else
      system("clear");
    #endif
    
    // Draw the current game state
    map_.Draw(snake_, food_);
    
    // Process input (simplified for this example)
    // In a real implementation, this would read actual user input
    
    // Move the snake
    snake_.Move(Direction::kRight);  // Simplified movement for demo
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      is_running_ = false;
      std::cout << "Game Over! Snake collided." << std::endl;
      break;
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      snake_.Grow();
      food_.Consume();
      food_.Generate(map_, snake_);
    }
    
    // Update game state
    rules_.UpdateGameState(&snake_, &food_, map_);
    
    // Control game speed
    std::this_thread::sleep_for(std::chrono::milliseconds(500));
  }
}