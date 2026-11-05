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
    : snake_(Position{10, 10}),  // Start snake at center of default 20x20 map
      food_(),
      map_(),
      rules_(map_) {
  // Initialize food at a random position
  food_.generate(map_);
}

void Game::run() {
  // Simple game loop for demonstration
  // In a real implementation, this would handle input, timing, and rendering
  
  // For now, just demonstrate the basic functionality
  std::cout << "Starting Snake Game..." << std::endl;
  
  // Draw initial state
  map_.draw();
  
  // Demonstrate snake movement and food consumption
  std::cout << "Snake length before: " << snake_.getLength() << std::endl;
  
  // Move snake (this is just a placeholder - real implementation would handle input)
  snake_.move(Position{0, 1});  // Move up
  
  // Check if food is consumed
  if (rules_.checkFoodConsumption(snake_, food_)) {
    snake_.grow();
    food_.consume();
    food_.generate(map_);  // Generate new food
  }
  
  std::cout << "Snake length after: " << snake_.getLength() << std::endl;
  
  std::cout << "Game ended." << std::endl;
}