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
    : snake_(),
      food_(),
      map_(20, 20),
      rules_() {}

void Game::Run() {
  // Initialize game state
  food_.Generate({10, 10});  // Place initial food
  
  // Simple game loop
  while (true) {
    // Clear screen (platform-specific)
    #ifdef _WIN32
      system("cls");
    #else
      system("clear");
    #endif
    
    // Draw current game state
    map_.Draw(snake_, food_);
    
    // Process input (simplified for this example)
    // In a real implementation, this would handle user input
    
    // Move snake
    snake_.Move(Direction::RIGHT);  // Simple movement for demo
    
    // Check for collisions
    if (rules_.CheckCollision(snake_.GetHeadPosition(), map_)) {
      std::cout << "Game Over! Snake hit the wall." << std::endl;
      break;
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_.GetHeadPosition(), food_)) {
      snake_.Grow();
      // Generate new food at random position
      food_.Generate({rand() % map_.GetWidth(), rand() % map_.GetHeight()});
    }
    
    // Brief pause for visualization
    usleep(500000);  // 0.5 seconds
  }
}