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
    : snake_(Position{5, 5}, 3),
      food_(),
      map_(10, 10),
      rules_() {}

void Game::Run() {
  std::cout << "Starting Snake Game..." << std::endl;
  
  // Initialize food
  food_.Generate(map_.GetDimensions());
  
  while (rules_.UpdateGameState(snake_, food_, map_)) {
    // In a real implementation, this would handle input, rendering, etc.
    // For this minimal implementation, we just simulate a game loop
    snake_.Move();
    
    // Simple collision check after each move
    if (rules_.CheckCollision(snake_, map_)) {
      std::cout << "Game Over! Snake collided with boundary." << std::endl;
      break;
    }
    
    // Check if food was consumed
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      snake_.Grow();
      food_.Consume();
      food_.Generate(map_.GetDimensions());
    }
    
    // Brief pause to make the game visible
    // In a real implementation, this would be replaced with actual rendering
    std::this_thread::sleep_for(std::chrono::milliseconds(500));
  }
  
  std::cout << "Game ended." << std::endl;
}