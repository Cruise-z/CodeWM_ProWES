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
    
    // Get user input (simplified - in a real implementation this would be more complex)
    char input;
    std::cout << "Use WASD to move, Q to quit: ";
    std::cin >> input;
    
    // Process user input
    switch (input) {
      case 'w':
      case 'W':
        snake_.move(Direction::UP);
        break;
      case 's':
      case 'S':
        snake_.move(Direction::DOWN);
        break;
      case 'a':
      case 'A':
        snake_.move(Direction::LEFT);
        break;
      case 'd':
      case 'D':
        snake_.move(Direction::RIGHT);
        break;
      case 'q':
      case 'Q':
        return;  // Exit the game
      default:
        // Invalid input, don't change direction
        break;
    }
    
    // Update game state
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
    
    // Simple delay to control game speed (platform-specific)
    #ifdef _WIN32
      Sleep(500);  // Windows sleep in milliseconds
    #else
      usleep(500000);  // Linux sleep in microseconds
    #endif
  }
}