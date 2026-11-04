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
      map_(10, 10),  // Default map size
      rules_(map_) {}

void Game::Run() {
  int score = 0;
  bool game_over = false;
  
  // Initialize game state
  food_.Generate(map_);
  
  while (!game_over) {
    // Clear screen (platform-specific)
    #ifdef _WIN32
      system("cls");
    #else
      system("clear");
    #endif
    
    // Draw the game state
    map_.Draw();
    snake_.Move();
    food_.Draw(); // Placeholder for drawing food
    
    // Check game state
    game_over = rules_.UpdateGameState(snake_, food_, score);
    
    // Simple delay for demonstration
    // In a real implementation, this would be replaced with proper timing
    for (volatile int i = 0; i < 1000000; ++i) {}
  }
  
  std::cout << "Game Over! Final Score: " << score << std::endl;
}