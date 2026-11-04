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

Game::Game() {}

void Game::Run() {
  // Initialize the game components
  // For simplicity, we'll start with a basic setup
  // In a more complete implementation, this would handle game initialization
  
  // Main game loop
  while (rules_.UpdateGameState(&snake_, &food_, map_)) {
    // Clear screen (platform-specific)
    #ifdef _WIN32
      system("cls");
    #else
      system("clear");
    #endif
    
    // Draw the current state
    map_.Draw();
    
    // Move the snake
    snake_.Move();
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      break; // Game over
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      // Grow the snake
      snake_.Grow();
      
      // Generate new food
      food_.Generate(map_.GetWidth(), map_.GetHeight());
    }
    
    // Small delay to control game speed
    // In a real implementation, this might use a timer
    // For now, we'll just add a simple pause
    #ifdef _WIN32
      Sleep(100); // Windows sleep in milliseconds
    #else
      usleep(100000); // Linux sleep in microseconds
    #endif
  }
  
  // Game over message
  std::cout << "Game Over! Final score: " << snake_.GetLength() << std::endl;
}