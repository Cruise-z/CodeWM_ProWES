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
      map_(),
      rules_() {
}

void Game::Run() {
  // Initialize game state
  food_.Generate();
  
  // Main game loop
  while (true) {
    // Clear screen (platform-specific)
    #ifdef _WIN32
      system("cls");
    #else
      system("clear");
    #endif
    
    // Draw the game map
    map_.Draw();
    
    // Draw the snake
    // In a real implementation, this would draw the snake on the map
    
    // Draw the food
    // In a real implementation, this would draw the food on the map
    
    // Move the snake
    snake_.Move(Direction::RIGHT);  // Default movement, in a real game this would be controlled by input
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      std::cout << "Game Over! Snake collided with itself or boundary." << std::endl;
      break;
    }
    
    // Check if food is consumed
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      // Grow the snake
      snake_.Grow();
      
      // Generate new food
      food_.Generate();
    }
    
    // Update game state
    rules_.UpdateGameState(snake_, food_, map_);
    
    // Small delay to control game speed
    // In a real implementation, this would be replaced with proper timing
    #ifdef _WIN32
      Sleep(100);  // Windows sleep in milliseconds
    #else
      usleep(100000);  // Linux sleep in microseconds
    #endif
  }
}