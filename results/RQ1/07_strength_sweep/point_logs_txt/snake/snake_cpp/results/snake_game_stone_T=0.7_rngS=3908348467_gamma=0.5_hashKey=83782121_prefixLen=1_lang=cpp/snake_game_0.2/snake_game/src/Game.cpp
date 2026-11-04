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
      map_(20, 20),  // Default map size 20x20
      rules_(map_) {
  // Initialize game state
  food_.Generate(map_);
}

void Game::Run() {
  bool game_over = false;
  
  while (!game_over) {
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
    std::cout << "Snake position: (" << snake_.GetPosition().first 
              << ", " << snake_.GetPosition().second << ")\n";
    
    // Draw the food
    // Note: This is a placeholder for actual drawing logic
    std::cout << "Food position: (" << food_.GetPosition().first 
              << ", " << food_.GetPosition().second << ")\n";
    
    // Move the snake
    snake_.Move();
    
    // Check for collisions
    if (rules_.CheckCollision(snake_)) {
      game_over = true;
      std::cout << "Game Over! Snake collided with itself or boundaries.\n";
      break;
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      // Grow the snake
      snake_.Grow();
      
      // Generate new food
      food_.Generate(map_);
    }
    
    // Update game state
    rules_.UpdateGameState(snake_, food_, game_over);
    
    // Small delay to control game speed
    // Note: This is a simple implementation; in practice, you might want
    // to use platform-specific timing functions
    for (volatile int i = 0; i < 10000000; ++i) {}
  }
}