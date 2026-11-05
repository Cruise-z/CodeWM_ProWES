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
      food_(snake_, map_),
      map_(),
      rules_() {}

void Game::Run() {
  // Initialize game state
  food_.Generate(map_, snake_);
  
  while (true) {
    // Clear screen (platform-specific)
    #ifdef _WIN32
      system("cls");
    #else
      system("clear");
    #endif
    
    // Draw the game state
    map_.Draw();
    snake_.Draw();
    food_.Draw();
    
    // Get user input for direction change
    // In a real implementation, this would read actual input
    // For now, we'll just move the snake forward
    snake_.Move();
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      std::cout << "Game Over! Snake collided with wall or itself." << std::endl;
      break;
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      snake_.Grow();
      food_.Consume();
      food_.Generate(map_, snake_);
    }
    
    // Update game state
    rules_.UpdateGameState(snake_, food_, map_);
    
    // Small delay to control game speed
    // In a real implementation, this would be more sophisticated
    #ifdef _WIN32
      Sleep(100); // Windows sleep in milliseconds
    #else
      usleep(100000); // Linux sleep in microseconds
    #endif
  }
}