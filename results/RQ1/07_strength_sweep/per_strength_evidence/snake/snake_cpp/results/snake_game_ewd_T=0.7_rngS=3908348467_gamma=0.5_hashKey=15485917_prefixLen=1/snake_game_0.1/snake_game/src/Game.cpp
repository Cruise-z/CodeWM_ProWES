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
  // Main game loop
  while (true) {
    // Clear screen (platform-specific)
    #ifdef _WIN32
        system("cls");
    #else
        system("clear");
    #endif
    
    // Draw the game map
    map_.draw();
    
    // Draw the snake
    // In a real implementation, this would involve drawing the snake on the map
    
    // Draw the food
    // In a real implementation, this would involve drawing the food on the map
    
    // Check for collisions
    if (rules_.checkCollision(snake_)) {
      std::cout << "Game Over! Snake collided with itself or boundaries." << std::endl;
      break;
    }
    
    // Check for food consumption
    if (rules_.checkFoodConsumption(snake_, food_)) {
      snake_.grow();
      food_.consume();
      food_.generate(map_);
    }
    
    // Move the snake (for demo purposes, we'll move it up)
    // In a real implementation, input would determine direction
    snake_.move(Direction::UP);
    
    // Simple delay for demonstration
    // In a real implementation, this would be replaced with proper timing
    #ifdef _WIN32
        Sleep(500);  // Windows sleep in milliseconds
    #else
        usleep(500000);  // Linux sleep in microseconds
    #endif
  }
}