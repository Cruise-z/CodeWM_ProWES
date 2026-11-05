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
    : snake_({{5, 5}}),   // Initialize snake at center of default map
      food_({0, 0}),      // Initialize food at origin
      map_(10, 10),       // Create 10x10 map
      rules_() {}         // Initialize rules

void Game::Run() {
  // Generate initial food
  food_.Generate(map_);
  
  // Main game loop
  while (rules_.UpdateGameState(&snake_, &food_, map_)) {
    // In a real implementation, this would handle input, rendering, etc.
    // For this simplified version, we'll just show the current state
    
    // Clear screen (platform dependent)
    #ifdef _WIN32
      system("cls");
    #else
      system("clear");
    #endif
    
    // Draw the game state
    map_.Draw();
    snake_.GetBody();  // Access body to demonstrate usage
    food_.GetPosition();  // Access food position to demonstrate usage
    
    // Simple delay to slow down the game loop
    // In a real implementation, this would be replaced with proper timing
    for (volatile int i = 0; i < 100000000; ++i) {}
  }
  
  std::cout << "Game Over!" << std::endl;
}