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
    : snake_(Point(10, 10)),
      food_(),
      map_(20, 20),
      rules_() {
  // Initialize food position
  food_.Generate(map_.GetWidth(), map_.GetHeight(), snake_);
}

void Game::Run() {
  std::cout << "Starting Snake Game...\n";
  
  // Main game loop
  while (true) {
    // Draw the current state
    map_.Draw();
    snake_.Move(Direction::kRight);  // For now, move right
    
    // Check if food is consumed
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      snake_.Grow();
      food_.Consume();
      food_.Generate(map_.GetWidth(), map_.GetHeight(), snake_);
    }
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      std::cout << "Game Over! Snake collided.\n";
      break;
    }
    
    // Update game state
    if (!rules_.UpdateGameState(snake_, food_, map_)) {
      std::cout << "Game Over!\n";
      break;
    }
    
    // Simple delay to make the game visible
    // In a real implementation, this would be replaced with proper timing
    for (volatile int i = 0; i < 100000000; ++i) {}
  }
}