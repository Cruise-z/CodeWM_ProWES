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
      rules_(),
      game_over_(false) {
  // Initialize food at a starting position
  food_.Generate(snake_);
}

void Game::run() {
  // Main game loop
  while (!game_over_) {
    // Draw the current state of the game
    map_.Draw();
    
    // Move the snake
    snake_.Move({0, 1});  // Move down by default
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      game_over_ = true;
      break;
    }
    
    // Check if food is consumed
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      // Grow the snake
      snake_.Grow();
      
      // Generate new food
      food_.Generate(snake_);
    }
    
    // Update game state
    rules_.UpdateGameState(game_over_, snake_, map_, food_);
    
    // Small delay to control game speed
    // In a real implementation, this would use proper timing
    // For now, just a simple pause
    std::cout << "Press Enter to continue...";
    std::cin.get();
  }
  
  // Game over message
  std::cout << "Game Over!" << std::endl;
}