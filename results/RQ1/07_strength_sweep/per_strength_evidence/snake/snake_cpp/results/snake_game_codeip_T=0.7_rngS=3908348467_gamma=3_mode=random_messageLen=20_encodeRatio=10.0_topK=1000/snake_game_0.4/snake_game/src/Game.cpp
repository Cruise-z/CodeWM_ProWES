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

void Game::run() {
  // Initialize game state
  std::cout << "Starting Snake Game..." << std::endl;
  map_.draw();
  
  // Simple game loop for demonstration
  // In a real implementation, this would be more complex
  // and handle user input, timing, etc.
  for (int i = 0; i < 5; ++i) {
    // Move snake
    snake_.move(Direction::RIGHT);
    
    // Check for collisions
    if (rules_.checkCollision(snake_, map_)) {
      std::cout << "Game Over! Collision detected." << std::endl;
      break;
    }
    
    // Check for food consumption
    if (rules_.checkFoodConsumption(snake_, food_)) {
      snake_.grow();
      food_.consume(map_.getWidth(), map_.getHeight());
      std::cout << "Food consumed! Snake grew." << std::endl;
    }
    
    // Update game state
    if (!rules_.updateGameState(snake_, food_, map_)) {
      std::cout << "Game Over!" << std::endl;
      break;
    }
    
    // Draw updated state
    map_.draw();
    std::cout << "Snake length: " << snake_.getLength() << std::endl;
  }
  
  std::cout << "Game finished." << std::endl;
}