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
    : snake_(Point{5, 5}),
      food_(10, 10),
      map_(10, 10),
      rules_() {
  // Initialize food at a valid position
  food_.Generate(snake_, map_.GetWidth(), map_.GetHeight());
}

void Game::Run() {
  std::cout << "Starting Snake Game...\n";
  
  while (true) {
    // Draw the current state of the game
    map_.Draw();
    snake_.Move();
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      std::cout << "Game Over! Snake collided.\n";
      break;
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      // Grow the snake
      snake_.Grow();
      
      // Generate new food
      food_.Generate(snake_, map_.GetWidth(), map_.GetHeight());
    }
    
    // Update game state
    if (!rules_.UpdateGameState(snake_, food_, map_)) {
      std::cout << "Game Over! Maximum ticks reached.\n";
      break;
    }
    
    // Small delay to make the game visible
    // In a real implementation, this would be replaced with proper timing
    // For now, we'll just add a simple pause
    std::cout << "Press Enter to continue...";
    std::cin.get();
  }
}