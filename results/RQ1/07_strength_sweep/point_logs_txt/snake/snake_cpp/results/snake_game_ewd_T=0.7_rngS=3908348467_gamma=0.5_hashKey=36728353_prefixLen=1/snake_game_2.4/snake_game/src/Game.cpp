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

/**
 * @brief Constructs a new Game instance.
 * 
 * Initializes all game components with default settings.
 */
Game::Game()
    : snake_(),
      food_(),
      map_(),
      rules_(map_) {
}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the game lifecycle including updating game state,
 * handling input, rendering, and checking for game over conditions.
 */
void Game::run() {
  // Generate initial food
  food_.generate(map_);
  
  // Main game loop
  while (true) {
    // Clear screen (placeholder for actual rendering)
    std::cout << "\033[2J\033[H"; // ANSI escape codes for clear screen
    
    // Draw the map
    map_.draw();
    
    // Move the snake
    snake_.move();
    
    // Check for collisions
    if (rules_.checkCollision(snake_)) {
      std::cout << "Game Over! Snake collided with boundary or itself." << std::endl;
      break;
    }
    
    // Check for food consumption
    if (rules_.checkFoodConsumption(snake_, food_)) {
      // Grow the snake
      snake_.grow();
      
      // Generate new food
      food_.generate(map_);
    }
    
    // Update game state
    rules_.updateGameState(&snake_, &food_);
    
    // Simple delay to control game speed
    // In a real implementation, this would be replaced with proper timing
    for (volatile int i = 0; i < 10000000; ++i) {}
  }
}