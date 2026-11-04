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
  // Initialize food at a random position
  food_.generate(map_);
}

void Game::run() {
  // Simple game loop for demonstration
  // In a real implementation, this would handle input, update game state,
  // and render the game continuously until game over
  std::cout << "Starting Snake Game..." << std::endl;
  
  // Draw initial state
  map_.draw();
  std::cout << "Snake length: " << snake_.getLength() << std::endl;
  std::cout << "Food position: (" << food_.getPosition().first << ", " 
            << food_.getPosition().second << ")" << std::endl;
  
  // Example movement and food consumption
  snake_.move(Direction::RIGHT);
  std::cout << "Moved snake right." << std::endl;
  
  // Check for food consumption
  if (rules_.checkFoodConsumption(snake_, food_)) {
    snake_.grow();
    std::cout << "Food consumed! Snake grew." << std::endl;
    food_.consume();
    food_.generate(map_);
  }
  
  // Check for collisions
  if (rules_.checkCollision(snake_)) {
    std::cout << "Game Over: Collision detected!" << std::endl;
    return;
  }
  
  // Draw updated state
  map_.draw();
  std::cout << "Final snake length: " << snake_.getLength() << std::endl;
}