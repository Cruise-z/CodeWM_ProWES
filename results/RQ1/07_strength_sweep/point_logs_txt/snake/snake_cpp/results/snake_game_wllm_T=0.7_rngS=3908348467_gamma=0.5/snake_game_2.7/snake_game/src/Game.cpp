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
  // Initialize the game with default settings
  food_.Generate(map_.GetWidth(), map_.GetHeight());
}

void Game::Run() {
  std::cout << "Starting Snake Game..." << std::endl;
  
  while (true) {
    // Move the snake
    snake_.Move(Direction::RIGHT);  // Default movement for demo
    
    // Check if food is consumed
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      // Grow the snake and generate new food
      snake_.Grow();
      food_.Generate(map_.GetWidth(), map_.GetHeight());
    }
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      std::cout << "Game Over! Snake collided." << std::endl;
      break;
    }
    
    // Update game state
    if (!rules_.UpdateGameState(snake_, food_, map_)) {
      std::cout << "Game Over!" << std::endl;
      break;
    }
    
    // Draw the game state (in a real implementation, this would render to screen)
    // For now, just print some info
    std::cout << "Snake head position: (" 
              << snake_.GetHeadPosition().first << ", " 
              << snake_.GetHeadPosition().second << ")" << std::endl;
    std::cout << "Food position: (" 
              << food_.GetPosition().first << ", " 
              << food_.GetPosition().second << ")" << std::endl;
    
    // Brief pause for demonstration
    // In a real game, this would be replaced with actual game loop timing
    break;  // For demo purposes, run only once
  }
}