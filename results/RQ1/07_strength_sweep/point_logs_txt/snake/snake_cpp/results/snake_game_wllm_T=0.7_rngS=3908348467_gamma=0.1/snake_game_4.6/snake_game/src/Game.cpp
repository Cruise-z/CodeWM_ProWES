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
    : snake_(Position{10, 10}),
      food_(),
      map_(20, 20),
      rules_() {
  // Initialize food at a random position
  food_.Generate(map_.GetWidth(), map_.GetHeight());
}

void Game::Run() {
  std::cout << "Starting Snake Game..." << std::endl;
  
  // Main game loop
  while (rules_.UpdateGameState(snake_, food_, map_)) {
    // Clear screen (platform-specific)
    #ifdef _WIN32
        system("cls");
    #else
        system("clear");
    #endif
    
    // Draw the game state
    map_.Draw();
    snake_.GetPositions(); // This might be used for drawing purposes
    
    // Simple delay for visualization (could be replaced with proper timing)
    // In a real implementation, this would be replaced with a proper game loop timing mechanism
    for (volatile int i = 0; i < 100000000; ++i) {}
  }
  
  std::cout << "Game Over!" << std::endl;
}