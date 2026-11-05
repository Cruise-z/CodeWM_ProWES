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
      food_(snake_),
      map_(),
      rules_() {}

void Game::Run() {
  // Main game loop
  while (true) {
    // Clear screen (platform-specific)
    #ifdef _WIN32
      system("cls");
    #else
      system("clear");
    #endif
    
    // Draw the current state of the game
    map_.Draw(snake_, food_);
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      std::cout << "Game Over! Snake collided with wall or itself." << std::endl;
      break;
    }
    
    // Check if food was consumed
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      // Grow the snake
      snake_.Grow();
      
      // Generate new food
      food_.Generate(map_);
    }
    
    // Move the snake
    snake_.Move(Direction::RIGHT);  // Default movement, in a real game this would be controlled by input
    
    // Small delay to control game speed
    #ifdef _WIN32
      Sleep(500);  // Windows sleep in milliseconds
    #else
      usleep(500000);  // Linux sleep in microseconds
    #endif
  }
}