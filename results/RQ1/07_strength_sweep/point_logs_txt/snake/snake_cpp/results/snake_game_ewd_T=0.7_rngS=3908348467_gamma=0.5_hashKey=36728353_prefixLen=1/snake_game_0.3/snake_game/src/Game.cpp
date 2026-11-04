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
  // Initialize game state
  food_.generate(map_);
}

void Game::run() {
  // Simple game loop for demonstration
  // In a real implementation, this would contain more complex logic
  // and potentially a proper game loop with timing control
  
  // For now, just demonstrate the basic functionality
  std::cout << "Starting game...\n";
  
  // Draw initial state
  map_.draw();
  
  // Move snake once
  snake_.move();
  
  // Check for collisions
  if (rules_.checkCollision(snake_)) {
    std::cout << "Game Over! Snake collided.\n";
    return;
  }
  
  // Check for food consumption
  if (rules_.checkFoodConsumption(snake_, food_)) {
    snake_.grow();
    food_.consume();
    food_.generate(map_);
  }
  
  std::cout << "Game running...\n";
}