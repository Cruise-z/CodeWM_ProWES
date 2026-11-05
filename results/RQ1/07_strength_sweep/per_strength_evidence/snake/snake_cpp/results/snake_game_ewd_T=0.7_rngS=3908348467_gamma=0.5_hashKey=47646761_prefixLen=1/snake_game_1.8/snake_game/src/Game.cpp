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
    : snake_(std::make_pair(5, 5)),
      food_(std::make_pair(8, 8)),
      map_(10, 10),
      rules_() {}

void Game::Run() {
  std::cout << "Starting Snake Game...\n";
  
  // Initial draw
  map_.Draw();
  std::cout << "Snake length: " << snake_.GetLength() << "\n";
  
  // Simple game loop for demonstration
  // In a real implementation, this would be more complex
  // and handle input, timing, etc.
  for (int i = 0; i < 3; ++i) {
    snake_.Move(Direction::kDown);
    std::cout << "Moved snake down\n";
    map_.Draw();
    std::cout << "Snake length: " << snake_.GetLength() << "\n";
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      snake_.Grow();
      std::cout << "Snake grew!\n";
      food_.Generate(map_.GetWidth(), map_.GetHeight());
    }
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      std::cout << "Game Over! Collision detected.\n";
      break;
    }
    
    // Update game state
    if (!rules_.UpdateGameState(snake_, food_, map_)) {
      std::cout << "Game Over!\n";
      break;
    }
  }
  
  std::cout << "Game ended.\n";
}