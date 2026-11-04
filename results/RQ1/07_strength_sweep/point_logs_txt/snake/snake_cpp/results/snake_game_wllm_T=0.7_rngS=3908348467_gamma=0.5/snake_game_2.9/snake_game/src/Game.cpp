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
      map_(20, 15),
      rules_() {
  // Initialize game state
  food_.Generate(map_.GetWidth(), map_.GetHeight());
}

void Game::Run() {
  std::cout << "Starting Snake Game..." << std::endl;
  
  // Main game loop
  while (true) {
    // Move the snake
    snake_.Move(Direction::RIGHT);  // Default movement, would be controlled by input in a real game
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      std::cout << "Game Over! Snake hit the boundary or itself." << std::endl;
      break;
    }
    
    // Check if food is consumed
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      // Grow the snake
      snake_.Grow();
      
      // Generate new food
      food_.Generate(map_.GetWidth(), map_.GetHeight());
    }
    
    // Update game state
    rules_.UpdateGameState(snake_, food_, map_);
    
    // Draw the game state (simplified for this example)
    std::cout << "Snake head position: (" 
              << snake_.GetHeadPosition().first << ", " 
              << snake_.GetHeadPosition().second << ")" << std::endl;
    std::cout << "Food position: (" 
              << food_.GetPosition().first << ", " 
              << food_.GetPosition().second << ")" << std::endl;
    
    // Simple delay to see the game progression
    // In a real implementation, this would be replaced with proper timing
    break;  // For demo purposes, just run once
  }
}