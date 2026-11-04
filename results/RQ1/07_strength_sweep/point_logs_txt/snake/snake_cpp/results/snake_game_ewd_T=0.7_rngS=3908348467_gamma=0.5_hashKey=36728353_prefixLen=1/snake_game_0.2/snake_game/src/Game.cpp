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
      map_(10, 10),  // Default map size
      rules_(map_) {
  // Initialize game state
  food_.generate(map_);
}

void Game::run() {
  // Simple game loop for demonstration
  // In a real implementation, this would contain proper game loop logic
  // with input handling, rendering, and timing
  
  // For now, just demonstrate the basic flow
  std::cout << "Starting game..." << std::endl;
  
  // Initial draw
  map_.draw();
  
  // Check initial state
  if (rules_.checkCollision(snake_)) {
    std::cout << "Game Over: Collision detected!" << std::endl;
    return;
  }
  
  // Check if food is consumed
  if (rules_.checkFoodConsumption(snake_, food_)) {
    snake_.grow();
    food_.generate(map_);
  }
  
  // Move snake
  snake_.move();
  
  // Update game state
  rules_.updateGameState(snake_, food_);
  
  std::cout << "Game running..." << std::endl;
}