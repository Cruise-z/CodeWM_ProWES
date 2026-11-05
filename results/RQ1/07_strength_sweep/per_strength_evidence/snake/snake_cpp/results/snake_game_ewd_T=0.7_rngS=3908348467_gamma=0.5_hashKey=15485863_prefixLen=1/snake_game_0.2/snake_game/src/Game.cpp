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
      map_(),
      rules_(map_) {
  // Initialize game state
  food_.generate(map_);
}

void Game::run() {
  // Simple game loop for demonstration
  // In a real implementation, this would handle input, update, render cycle
  
  // For now, just demonstrate the basic functionality
  std::cout << "Starting Snake Game..." << std::endl;
  
  // Draw initial state
  map_.draw();
  
  // Demonstrate snake movement
  snake_.move(Direction::RIGHT);
  std::cout << "Snake moved right." << std::endl;
  
  // Demonstrate food generation
  food_.generate(map_);
  std::cout << "Food generated." << std::endl;
  
  // Demonstrate rules checking
  if (rules_.checkFoodConsumption(snake_, food_)) {
    snake_.grow();
    std::cout << "Snake grew!" << std::endl;
  }
  
  // Demonstrate collision detection
  if (rules_.checkCollision(snake_)) {
    std::cout << "Collision detected!" << std::endl;
  }
  
  std::cout << "Game ended." << std::endl;
}