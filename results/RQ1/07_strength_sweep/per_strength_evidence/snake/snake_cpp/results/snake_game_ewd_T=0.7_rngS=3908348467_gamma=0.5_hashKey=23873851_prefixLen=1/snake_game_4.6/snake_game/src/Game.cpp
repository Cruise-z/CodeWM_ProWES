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

namespace snake_game {

Game::Game()
    : snake_(),
      food_(),
      map_(),
      rules_() {}

void Game::run() {
  // Initialize food at a valid position
  food_.Generate(map_.GetHeight() - 1, map_.GetWidth() - 1);
  
  // Main game loop
  while (rules_.UpdateGameState(&snake_, &food_, map_)) {
    // Draw the current state of the game
    map_.Draw();
    
    // Display snake and food positions
    std::cout << "Snake segments: ";
    auto segments = snake_.GetSegments();
    for (const auto& segment : segments) {
      std::cout << "(" << segment.first << "," << segment.second << ") ";
    }
    std::cout << "\n";
    
    std::cout << "Food position: (" 
              << food_.GetPosition().first << "," 
              << food_.GetPosition().second << ")\n";
    
    // For demonstration purposes, we'll simulate input
    // In a real implementation, this would handle user input
    snake_.Move();
    
    // Check if food was consumed
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      snake_.Grow();
      food_.Consume();
      food_.Generate(map_.GetHeight() - 1, map_.GetWidth() - 1);
    }
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      std::cout << "Game Over! Snake collided with boundary or itself.\n";
      break;
    }
    
    // Brief pause to visualize the game
    // In a real implementation, this might be replaced with a proper delay
    std::cout << "Press Enter to continue...";
    std::cin.get();
  }
}

}  // namespace snake_game