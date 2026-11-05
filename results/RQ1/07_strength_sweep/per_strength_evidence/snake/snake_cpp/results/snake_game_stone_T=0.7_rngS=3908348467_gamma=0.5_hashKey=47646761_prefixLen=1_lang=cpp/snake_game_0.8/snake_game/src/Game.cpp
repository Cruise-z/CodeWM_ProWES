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
    : snake_(Point(5, 5)),
      food_(10, 10),
      map_(10, 10),
      rules_(map_) {
  // Initialize game components with default values
  // Snake starts at center of map
  // Food is generated at random position
  // Map is 10x10
  // Rules engine uses the map
}

void Game::Run() {
  // Main game loop
  bool game_over = false;
  uint32_t score = 0;
  
  while (!game_over) {
    // Draw the current game state
    map_.Draw();
    
    // Move the snake
    snake_.Move(Direction::UP); // Default movement, would be controlled by input in real implementation
    
    // Check for collisions
    if (rules_.CheckCollision(snake_)) {
      game_over = true;
      break;
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      // Grow the snake
      snake_.Grow();
      
      // Generate new food
      food_.Generate(snake_);
      
      // Increase score
      score = rules_.UpdateGameState(snake_, food_, score);
    }
    
    // In a real implementation, this would be replaced with actual input handling
    // For now, we'll just simulate a small delay
    // This is where you'd add input processing and game state updates
  }
  
  std::cout << "Game Over! Final Score: " << score << std::endl;
}