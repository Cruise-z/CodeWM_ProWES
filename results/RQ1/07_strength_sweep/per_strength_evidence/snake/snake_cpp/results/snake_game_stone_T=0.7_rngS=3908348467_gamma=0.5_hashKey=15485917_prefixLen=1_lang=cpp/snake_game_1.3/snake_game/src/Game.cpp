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
  // Initialize game components
  food_.Generate(map_);
}

void Game::Run() {
  std::cout << "Starting Snake Game...\n";
  
  // Main game loop
  while (true) {
    // Clear screen (platform-specific)
    #ifdef _WIN32
        system("cls");
    #else
        system("clear");
    #endif
    
    // Draw the game map
    map_.Draw();
    
    // Draw the snake
    // Note: This is a simplified drawing - in a real implementation,
    // this would draw the snake's body segments
    
    // Draw the food
    // Note: This is a simplified drawing - in a real implementation,
    // this would draw the food at its position
    
    // Check for collisions
    if (rules_.CheckCollision(snake_)) {
      std::cout << "Game Over! Snake collided with wall or itself.\n";
      break;
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      snake_.Grow();
      food_.Generate(map_);
    }
    
    // Move the snake
    // In a real implementation, this would get input from user
    // For now, we'll just move in a fixed direction
    snake_.Move(Direction::kRight);
    
    // Small delay to control game speed
    // Note: In a real implementation, this would use proper timing
    // For simplicity, we'll just sleep for a bit
    #ifdef _WIN32
        Sleep(500); // Windows sleep in milliseconds
    #else
        usleep(500000); // Linux sleep in microseconds
    #endif
  }
}