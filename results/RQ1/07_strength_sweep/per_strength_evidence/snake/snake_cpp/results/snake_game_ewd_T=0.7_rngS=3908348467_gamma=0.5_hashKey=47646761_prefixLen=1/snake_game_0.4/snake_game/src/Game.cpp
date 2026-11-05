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
  // Initialize the game with default settings
  food_.Generate(map_);
}

void Game::Run() {
  bool game_over = false;
  
  // Main game loop
  while (!game_over) {
    // Clear screen (platform-specific)
    #ifdef _WIN32
      system("cls");
    #else
      system("clear");
    #endif
    
    // Draw the game map
    map_.Draw();
    
    // Draw the snake
    std::cout << "Snake position: ";
    auto snake_positions = snake_.GetPositions();
    for (const auto& pos : snake_positions) {
      std::cout << "(" << pos.x << "," << pos.y << ") ";
    }
    std::cout << std::endl;
    
    // Draw the food
    auto food_pos = food_.GetPosition();
    std::cout << "Food position: (" << food_pos.first << "," << food_pos.second << ")" << std::endl;
    
    // Check for collisions
    if (rules_.CheckCollision(snake_)) {
      std::cout << "Game Over! Snake collided." << std::endl;
      game_over = true;
      break;
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      snake_.Grow();
      food_.Generate(map_);
    }
    
    // Move the snake
    snake_.Move(Direction::kRight); // Default movement, in a real game this would be controlled by input
    
    // Small delay to control game speed
    std::this_thread::sleep_for(std::chrono::milliseconds(500));
  }
}