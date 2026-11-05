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
      food_(Point(10, 10)),
      map_(10, 10),
      rules_() {}

void Game::Run() {
  std::cout << "Starting Snake Game...\n";
  
  // Initialize food position
  food_.Generate(snake_, Point(map_.GetWidth(), map_.GetHeight()));
  
  // Simple game loop for demonstration
  for (int i = 0; i < 10; ++i) {
    // Move snake
    snake_.Move(Direction::UP);
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      snake_.Grow();
      food_.Generate(snake_, Point(map_.GetWidth(), map_.GetHeight()));
    }
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      std::cout << "Game Over! Collision detected.\n";
      break;
    }
    
    // Update game state
    rules_.UpdateGameState(snake_, food_, map_);
    
    // Draw the current state
    map_.Draw();
    
    std::cout << "Snake length: " << snake_.GetLength() << "\n";
    std::cout << "Food position: (" << food_.GetPosition().x << ", " 
              << food_.GetPosition().y << ")\n";
    std::cout << "---\n";
  }
}