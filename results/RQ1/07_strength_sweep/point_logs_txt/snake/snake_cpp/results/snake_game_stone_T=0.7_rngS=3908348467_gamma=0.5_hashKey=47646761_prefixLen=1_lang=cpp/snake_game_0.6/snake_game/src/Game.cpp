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
      rules_() {
  // Initialize food position
  food_.Generate(snake_);
}

void Game::Run() {
  std::cout << "Starting Snake Game...\n";
  
  while (true) {
    // Draw the current state
    map_.Draw();
    snake_.Move(Direction::UP);  // For demo purposes, always move up
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      std::cout << "Game Over! Collision detected.\n";
      break;
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      snake_.Grow();
      food_.Consume();
      food_.Generate(snake_);
    }
    
    // Update game state
    if (!rules_.UpdateGameState(snake_, food_, map_)) {
      std::cout << "Game Over!\n";
      break;
    }
    
    // Brief pause for demonstration
    // In a real implementation, this would be replaced with proper game loop timing
    std::cout << "Snake size: " << snake_.GetSize() << "\n";
    std::cout << "Food consumed: " << (food_.IsConsumed() ? "Yes" : "No") << "\n";
    std::cout << "Press Enter to continue...";
    std::cin.get();
  }
}