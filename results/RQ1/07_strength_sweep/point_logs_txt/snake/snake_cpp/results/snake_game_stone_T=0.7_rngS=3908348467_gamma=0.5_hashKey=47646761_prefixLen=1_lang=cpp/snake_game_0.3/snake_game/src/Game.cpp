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
#include <chrono>
#include <thread>

Game::Game()
    : snake_(),
      food_(),
      map_(20, 20),
      rules_(map_) {
  // Initialize the game state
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
    // In a real implementation, you would draw the snake on the map
    std::cout << "Snake position: (" << snake_.GetPosition().first 
              << ", " << snake_.GetPosition().second << ")\n";
    
    // Draw the food
    if (!food_.IsEaten()) {
      std::cout << "Food position: (" << food_.GetPosition().first 
                << ", " << food_.GetPosition().second << ")\n";
    } else {
      std::cout << "Food eaten!\n";
    }
    
    // Move the snake
    snake_.Move(Direction::kRight); // For demo purposes, always move right
    
    // Check for collisions
    if (rules_.CheckCollision(snake_)) {
      std::cout << "Game Over! Collision detected.\n";
      break;
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      snake_.Grow();
      food_.Consume();
      food_.Generate(map_);
    }
    
    // Update game state
    if (!rules_.UpdateGameState(&snake_, &food_)) {
      std::cout << "Game Over!\n";
      break;
    }
    
    // Small delay for visualization
    std::this_thread::sleep_for(std::chrono::milliseconds(500));
  }
}