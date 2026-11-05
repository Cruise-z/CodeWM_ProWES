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
      map_(20, 20),
      rules_(map_) {
  // Initialize game components
  food_.generate(map_);
}

void Game::run() {
  // Simple game loop for demonstration
  // In a full implementation, this would handle input, update, and render cycles
  std::cout << "Starting Snake Game..." << std::endl;
  
  // For now, just show initial state
  map_.draw();
  std::cout << "Snake size: " << snake_.getSize() << std::endl;
  std::cout << "Food position: (" << food_.getPosition().first 
            << ", " << food_.getPosition().second << ")" << std::endl;
  
  // Simulate one move and food consumption
  snake_.move({0, 1}); // Move right
  if (rules_.checkFoodConsumption(snake_, food_)) {
    snake_.grow();
    food_.consume();
    food_.generate(map_);
  }
  
  std::cout << "After move and possible food consumption:" << std::endl;
  std::cout << "Snake size: " << snake_.getSize() << std::endl;
  std::cout << "Game ended." << std::endl;
}