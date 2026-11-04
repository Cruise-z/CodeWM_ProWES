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
      map_(20, 20),  // Default map size
      rules_() {}

void Game::Run() {
  // Initialize game state
  // Generate initial food
  food_.Generate(Position(10, 10));
  
  // Main game loop
  while (true) {
    // Clear screen (platform-specific)
    #ifdef _WIN32
        system("cls");
    #else
        system("clear");
    #endif
    
    // Draw the game state
    map_.Draw();
    snake_.Grow(); // Grow snake (simplified for demo)
    
    // Process input (placeholder - would normally get input from user)
    // For demo purposes, we'll just move the snake right
    snake_.Move(Direction::RIGHT);
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      std::cout << "Game Over! Snake collided with boundary or itself." << std::endl;
      break;
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      // Consume the food
      food_.Consume();
      
      // Generate new food at random position
      // In a real game, this would be more sophisticated
      food_.Generate(Position(5, 5));
      
      // Grow the snake
      snake_.Grow();
    }
    
    // Brief pause for visualization
    // In a real game, this would be replaced with proper timing
    #ifdef _WIN32
        Sleep(500);  // Windows sleep
    #else
        usleep(500000);  // Linux sleep (microseconds)
    #endif
  }
}