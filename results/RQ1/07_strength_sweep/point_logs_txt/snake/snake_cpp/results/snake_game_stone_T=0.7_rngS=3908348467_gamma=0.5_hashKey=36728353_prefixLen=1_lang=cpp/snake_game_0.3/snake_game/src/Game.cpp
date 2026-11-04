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
    // Clear screen (platform dependent)
    #ifdef _WIN32
      system("cls");
    #else
      system("clear");
    #endif
    
    // Draw the game map
    map_.Draw();
    
    // Draw the snake
    // Note: This is a placeholder for actual drawing logic
    std::cout << "Drawing snake at positions: ";
    const auto& body = snake_.GetBody();
    for (const auto& segment : body) {
      std::cout << "(" << segment.first << "," << segment.second << ") ";
    }
    std::cout << "\n";
    
    // Draw the food
    // Note: This is a placeholder for actual drawing logic
    if (food_.IsAlive()) {
      auto food_pos = food_.GetPosition();
      std::cout << "Drawing food at: (" << food_pos.first << "," << food_pos.second << ")\n";
    } else {
      std::cout << "Food consumed!\n";
    }
    
    // Check for collisions
    if (rules_.CheckCollision(snake_)) {
      std::cout << "Game Over! Snake collided.\n";
      break;
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      snake_.Grow();
      food_.Consume();
      food_.Generate(map_);
    }
    
    // Move the snake
    // For demo purposes, we'll just move right
    snake_.Move(Direction::kRight);
    
    // Small delay to make the game visible
    // Note: This is platform-dependent and might need adjustment
    #ifdef _WIN32
      Sleep(500);  // Windows sleep in milliseconds
    #else
      usleep(500000);  // Linux sleep in microseconds
    #endif
  }
}