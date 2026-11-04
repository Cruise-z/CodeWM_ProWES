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
      rules_() {
  // Initialize the snake at the center of the map
  snake_.setPosition({map_.getWidth() / 2, map_.getHeight() / 2});
  // Generate initial food
  food_.generate(map_.getWidth(), map_.getHeight());
}

void Game::run() {
  // Main game loop
  while (true) {
    // Clear screen (platform dependent)
    #ifdef _WIN32
      system("cls");
    #else
      system("clear");
    #endif
    
    // Draw the map
    map_.draw();
    
    // Move the snake
    snake_.move();
    
    // Check for collisions
    if (rules_.checkCollision(snake_, map_)) {
      std::cout << "Game Over!" << std::endl;
      break;
    }
    
    // Check for food consumption
    if (rules_.checkFoodConsumption(snake_, food_)) {
      // Grow the snake
      snake_.grow();
      
      // Generate new food
      food_.generate(map_.getWidth(), map_.getHeight());
    }
    
    // Update game state
    rules_.updateGameState(snake_, food_);
    
    // Small delay to control game speed
    // In a real implementation, this would be replaced with proper timing
    for (volatile int i = 0; i < 10000000; ++i) {}
  }
}