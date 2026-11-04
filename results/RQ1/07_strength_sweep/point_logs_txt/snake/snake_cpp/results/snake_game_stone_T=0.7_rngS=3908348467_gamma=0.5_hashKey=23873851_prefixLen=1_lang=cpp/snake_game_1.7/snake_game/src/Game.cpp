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
      map_(20, 20),
      rules_() {
  // Initialize food at start
  food_.Generate(map_);
}

void Game::Run() {
  std::cout << "Starting Snake Game...\n";
  
  // Main game loop
  while (true) {
    // Move snake
    snake_.Move(Direction::kRight);  // Default movement, would be controlled by input in real game
    
    // Check for collisions
    if (rules_.CheckSelfCollision(snake_)) {
      std::cout << "Game Over! Snake collided with itself.\n";
      break;
    }
    
    // Check if food is eaten
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      snake_.Grow();
      food_.Consume();
      food_.Generate(map_);
    }
    
    // Update game state
    if (!rules_.UpdateGameState(snake_, food_, map_)) {
      std::cout << "Game Over!\n";
      break;
    }
    
    // Draw the game state (in a real implementation, this would render to screen)
    // For now, just print snake position
    auto head_pos = snake_.GetHeadPosition();
    std::cout << "Snake head at: (" << head_pos.x << ", " << head_pos.y << ")\n";
    
    // Small delay to make the game visible
    // In a real implementation, this would be replaced with proper timing
    // For now, we'll just break after a few iterations to avoid infinite loop in tests
    static int iteration = 0;
    if (++iteration > 5) {
      break;
    }
  }
  
  std::cout << "Game ended.\n";
}