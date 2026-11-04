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
    : snake_(Point(5, 5)),
      food_(Point(8, 8)),
      map_(10, 10),
      rules_() {
  // Initialize game components with default values
  // Snake starts at center of map
  // Food starts at a fixed position
  // Map is 10x10
}

void Game::Run() {
  std::cout << "Starting Snake Game...\n";
  
  // Generate initial food
  food_.Generate(snake_, map_.GetWidth(), map_.GetHeight());
  
  // Main game loop
  while (true) {
    // Clear screen (platform-specific)
    #ifdef _WIN32
      system("cls");
    #else
      system("clear");
    #endif
    
    // Draw the current state
    map_.Draw();
    snake_.Move();
    
    // Check if food was consumed
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      snake_.Grow();
      food_.Generate(snake_, map_.GetWidth(), map_.GetHeight());
    }
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      std::cout << "Game Over! Snake collided.\n";
      break;
    }
    
    // Update game state
    if (!rules_.UpdateGameState(snake_, food_, map_)) {
      std::cout << "Game Over!\n";
      break;
    }
    
    // Small delay to control game speed
    usleep(500000); // 0.5 seconds
  }
}