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

Game::Game() : snake_({0, 0}), food_({1, 1}), map_(10, 10), rules_() {}

void Game::Run() {
  // Initialize game state
  food_.Generate(map_.GetWidth(), map_.GetHeight());
  
  // Main game loop
  while (rules_.UpdateGameState(&snake_, &food_, map_)) {
    // Clear screen (platform-specific)
    #ifdef _WIN32
      system("cls");
    #else
      system("clear");
    #endif
    
    // Draw game elements
    map_.Draw();
    snake_.Move();
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      break;
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      snake_.Grow();
      food_.Generate(map_.GetWidth(), map_.GetHeight());
    }
    
    // Small delay to control game speed
    // In a real implementation, this would be replaced with proper timing
    // For now, just a simple pause
    for (volatile int i = 0; i < 10000000; ++i) {}
  }
  
  // Game over message
  std::cout << "Game Over! Final score: " << snake_.GetLength() << std::endl;
}