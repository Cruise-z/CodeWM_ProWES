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
  while (true) {
    // Clear screen (platform-specific)
    #ifdef _WIN32
      system("cls");
    #else
      system("clear");
    #endif
    
    // Draw game elements
    map_.Draw();
    snake_.GetBody(); // This forces rendering of snake body
    
    // Process input (simplified for this example)
    // In a real implementation, this would handle user input
    
    // Move snake
    snake_.Move(Direction::kRight); // Default movement for demo
    
    // Check game rules
    if (!rules_.UpdateGameState(snake_, food_, map_)) {
      break; // Game over
    }
    
    // Small delay for visualization
    #ifdef _WIN32
      Sleep(500); // Windows sleep in milliseconds
    #else
      usleep(500000); // Linux sleep in microseconds
    #endif
  }
  
  std::cout << "Game Over!" << std::endl;
}