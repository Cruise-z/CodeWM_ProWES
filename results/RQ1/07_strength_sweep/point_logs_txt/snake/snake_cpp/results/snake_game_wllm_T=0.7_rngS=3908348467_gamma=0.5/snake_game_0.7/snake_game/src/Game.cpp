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
      rules_() {}

void Game::Run() {
  // Initialize game state
  food_.Generate();
  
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
    snake_.GetPosition(); // This might be used for drawing in a real implementation
    food_.Generate(); // This might be used for drawing in a real implementation
    
    // Simple delay for demonstration purposes
    // In a real implementation, this would be replaced with proper timing
    for (volatile int i = 0; i < 1000000; ++i) {}
  }
  
  std::cout << "Game Over!" << std::endl;
}