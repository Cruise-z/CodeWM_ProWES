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
      rules_() {
  // Initialize game state
  food_.Generate({10, 10});  // Place initial food at center
}

void Game::run() {
  bool game_over = false;
  
  while (!game_over) {
    // In a real implementation, this would handle input, update, render cycle
    // For now, we'll just demonstrate the orchestration
    
    // Move the snake
    snake_.Move();
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      game_over = true;
      break;
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      // Grow the snake
      snake_.Grow();
      
      // Generate new food
      // In a real implementation, this would avoid placing food on snake
      food_.Generate({5, 5});
    }
    
    // Update game state
    if (!rules_.UpdateGameState(snake_, food_, game_over)) {
      break;
    }
    
    // In a real implementation, this would handle rendering
    // For now, just print some debug info
    std::cout << "Snake size: " << snake_.GetSize() << std::endl;
    std::cout << "Food position: (" << food_.GetPosition().x << ", " 
              << food_.GetPosition().y << ")" << std::endl;
  }
  
  std::cout << "Game Over!" << std::endl;
}