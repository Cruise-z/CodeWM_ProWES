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
}

void Game::Run() {
  // Initialize game state
  food_.Generate();
  
  // Main game loop
  while (rules_.UpdateGameState(snake_, food_, map_)) {
    // In a real implementation, this would handle input, update display, etc.
    // For this minimal implementation, we just show the current state
    
    // Draw the map (placeholder)
    map_.Draw();
    
    // Display snake position
    auto snake_pos = snake_.GetPosition();
    std::cout << "Snake position: ";
    for (const auto& pos : snake_pos) {
      std::cout << "(" << pos.first << "," << pos.second << ") ";
    }
    std::cout << std::endl;
    
    // Display food position
    auto food_pos = food_.GetPosition();
    std::cout << "Food position: (" << food_pos.first << "," << food_pos.second << ")" << std::endl;
    
    // Simple delay to visualize the game state
    // In a real implementation, this would be replaced with proper game loop timing
    std::cout << "Press Enter to continue..." << std::endl;
    std::cin.get();
  }
  
  std::cout << "Game Over!" << std::endl;
}