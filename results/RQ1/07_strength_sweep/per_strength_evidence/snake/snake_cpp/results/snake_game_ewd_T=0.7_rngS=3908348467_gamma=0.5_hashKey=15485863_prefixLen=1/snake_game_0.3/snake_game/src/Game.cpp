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
  // Initialize food position
  food_.generate(map_, snake_);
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
    
    // Draw the game state
    map_.draw(snake_, food_);
    
    // Get user input (simplified for this example)
    char input;
    std::cout << "Enter direction (w/a/s/d): ";
    std::cin.get(input);
    
    // Process input and update game state
    switch (input) {
      case 'w':
        snake_.move(Direction::UP);
        break;
      case 'a':
        snake_.move(Direction::LEFT);
        break;
      case 's':
        snake_.move(Direction::DOWN);
        break;
      case 'd':
        snake_.move(Direction::RIGHT);
        break;
      default:
        // Invalid input, continue with current direction
        break;
    }
    
    // Update game state based on rules
    rules_.updateGameState(snake_, food_, map_);
    
    // Check for collisions
    if (rules_.checkCollision(snake_)) {
      std::cout << "Game Over! Snake collided with itself or boundaries." << std::endl;
      break;
    }
    
    // Check for food consumption
    if (rules_.checkFoodConsumption(snake_, food_)) {
      snake_.grow();
      food_.generate(map_, snake_);
    }
    
    // Small delay to control game speed
    usleep(500000); // 0.5 seconds
  }
}