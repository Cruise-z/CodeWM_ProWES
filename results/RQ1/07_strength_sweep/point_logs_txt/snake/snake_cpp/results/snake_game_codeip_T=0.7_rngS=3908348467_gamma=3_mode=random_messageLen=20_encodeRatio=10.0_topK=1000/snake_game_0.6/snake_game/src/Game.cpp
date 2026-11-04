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
  // Initialize the game state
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
    
    // Draw the game state
    map_.draw();
    
    // Move the snake
    snake_.move();
    
    // Check for collisions
    if (rules_.checkCollision(snake_)) {
      std::cout << "Game Over! Snake collided with itself or the boundary." << std::endl;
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
    rules_.updateGameState(snake_, food_, map_);
    
    // Small delay to control game speed
    // In a real implementation, you might want to use a more sophisticated timing mechanism
    #ifdef _WIN32
        Sleep(500);  // Windows sleep in milliseconds
    #else
        usleep(500000);  // Linux sleep in microseconds
    #endif
  }
}