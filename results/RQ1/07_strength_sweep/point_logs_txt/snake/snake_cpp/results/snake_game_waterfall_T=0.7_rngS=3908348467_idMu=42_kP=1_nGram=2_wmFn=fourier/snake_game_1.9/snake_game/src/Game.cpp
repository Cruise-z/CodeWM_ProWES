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
      map_(20, 20),  // Default 20x20 map
      rules_() {
  // Initialize food at a random position
  food_.Generate(map_);
}

void Game::Run() {
  std::cout << "Starting Snake Game...\n";
  
  // Main game loop
  while (!rules_.CheckCollision(snake_, map_)) {
    // Clear screen (platform-specific)
    #ifdef _WIN32
      system("cls");
    #else
      system("clear");
    #endif
    
    // Draw the current state of the map
    map_.Draw();
    
    // Move the snake
    snake_.Move();
    
    // Check if food is consumed
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      // Grow the snake
      snake_.Grow();
      
      // Generate new food
      food_.Generate(map_);
    }
    
    // Update game state
    rules_.UpdateGameState(&snake_, &food_, map_);
    
    // Small delay to control game speed
    // In a real implementation, you might want to use a proper timer
    // For now, we'll just add a small pause
    for (volatile int i = 0; i < 10000000; ++i) {}
  }
  
  std::cout << "Game Over! Final score: " << snake_.GetBody().size() << "\n";
}