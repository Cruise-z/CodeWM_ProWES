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
  // Snake starts at center of the map
  snake_.SetPosition({10, 10});
  // Generate initial food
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
    // In a real implementation, this would involve drawing the snake segments
    // For now, we'll just show the snake's head position
    std::cout << "Snake head at: (" << snake_.GetPosition().first 
              << ", " << snake_.GetPosition().second << ")\n";
    
    // Draw the food
    std::cout << "Food at: (" << food_.GetPosition().first 
              << ", " << food_.GetPosition().second << ")\n";
    
    // Move the snake
    snake_.Move();
    
    // Check for collisions
    if (rules_.CheckCollision(snake_)) {
      game_over = true;
      std::cout << "Game Over! Snake hit the wall or itself.\n";
      break;
    }
    
    // Check if food is consumed
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      // Grow the snake
      snake_.Grow();
      
      // Generate new food
      food_.Generate(map_);
      
      std::cout << "Food consumed! Snake grew.\n";
    }
    
    // Update game state
    rules_.UpdateGameState(snake_, food_, game_over);
    
    // Small delay to control game speed
    std::this_thread::sleep_for(std::chrono::milliseconds(500));
  }
}