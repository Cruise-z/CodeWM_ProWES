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
      map_(20, 20),  // Default map size
      rules_(map_) {
  // Initialize game state
  food_.Generate(map_);
}

void Game::Run() {
  // Simple game loop for demonstration
  // In a real implementation, this would likely involve input handling,
  // timing, and more complex state management
  
  std::cout << "Starting Snake Game...\n";
  
  // Initial draw
  map_.Draw();
  
  // For now, just show the initial state
  std::cout << "Snake position: (" << snake_.GetPosition().x << ", " 
            << snake_.GetPosition().y << ")\n";
  std::cout << "Food position: (" << food_.GetPosition().x << ", " 
            << food_.GetPosition().y << ")\n";
  
  // Simple test of rules
  int32_t score = 0;
  rules_.UpdateGameState(snake_, food_, score);
  
  std::cout << "Game running... (This is a simplified demo)\n";
}