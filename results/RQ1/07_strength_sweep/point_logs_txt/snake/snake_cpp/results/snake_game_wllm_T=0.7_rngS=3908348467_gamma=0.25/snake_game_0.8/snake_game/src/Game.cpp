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
    : snake_(Position(5, 5)),
      food_(Position(8, 8)),
      map_(10, 10),
      rules_() {
}

void Game::Run() {
  std::cout << "Starting Snake Game...\n";
  
  // Initialize game state
  food_.Generate(snake_, Position(map_.GetWidth(), map_.GetHeight()));
  
  // Simple game loop for demonstration
  while (true) {
    // Draw the game state
    map_.Draw();
    std::cout << "Snake length: " << snake_.GetLength() << "\n";
    
    // Move the snake (in a real game, this would be based on input)
    snake_.Move(Direction::RIGHT);
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      std::cout << "Game Over! Snake collided.\n";
      break;
    }
    
    // Check if food is consumed
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      // Grow the snake
      snake_.Grow();
      
      // Generate new food
      food_.Generate(snake_, Position(map_.GetWidth(), map_.GetHeight()));
    }
    
    // Update game state
    if (!rules_.UpdateGameState(&snake_, &food_, map_)) {
      std::cout << "Game Over!\n";
      break;
    }
    
    // Brief pause for visualization
    // In a real implementation, this would be replaced with proper timing
    #ifdef _WIN32
    Sleep(500);  // Windows sleep
    #else
    usleep(500000);  // Unix sleep (microseconds)
    #endif
  }
}