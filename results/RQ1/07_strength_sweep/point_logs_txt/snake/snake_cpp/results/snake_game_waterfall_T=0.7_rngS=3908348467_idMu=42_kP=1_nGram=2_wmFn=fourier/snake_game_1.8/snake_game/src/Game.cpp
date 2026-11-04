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
  // Initialize game components
  food_.Generate(map_.GetWidth() - 1, map_.GetHeight() - 1);
}

void Game::Run() {
  int score = 0;
  bool game_running = true;
  
  std::cout << "Starting Snake Game...\n";
  
  // Main game loop
  while (game_running) {
    // Clear screen (platform-specific)
    #ifdef _WIN32
      system("cls");
    #else
      system("clear");
    #endif
    
    // Draw the game map
    map_.Draw();
    
    // Draw the snake
    std::cout << "Snake position: (" 
              << snake_.GetHeadPosition().first << ", " 
              << snake_.GetHeadPosition().second << ")\n";
    
    // Draw the food
    if (food_.IsAvailable()) {
      std::cout << "Food position: (" 
                << food_.GetPosition().first << ", " 
                << food_.GetPosition().second << ")\n";
    } else {
      std::cout << "Food position: (none)\n";
    }
    
    // Display score
    std::cout << "Score: " << score << "\n";
    
    // Update game state
    game_running = rules_.UpdateGameState(snake_, food_, map_, score);
    
    // Simple delay for demonstration purposes
    // In a real implementation, this would be replaced with proper game timing
    for (volatile int i = 0; i < 100000000; ++i) {}
  }
  
  std::cout << "Game Over! Final Score: " << score << "\n";
}