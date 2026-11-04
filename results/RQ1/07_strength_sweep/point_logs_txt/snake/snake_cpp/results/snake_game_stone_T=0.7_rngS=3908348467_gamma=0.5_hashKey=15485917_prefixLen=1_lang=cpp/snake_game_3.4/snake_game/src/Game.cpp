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

/**
 * @brief Constructs a new Game instance.
 * 
 * Initializes all game components including the snake,
 * food, map, and rules.
 */
Game::Game()
    : snake_(Snake({10, 10})),
      food_(Food({5, 5})),
      map_(Map(20, 20)),
      rules_(Rules(map_)) {}

/**
 * @brief Runs the main game loop.
 * 
 * This method orchestrates the game execution by repeatedly
 * calling the update cycle until the game ends.
 */
void Game::Run() {
  bool game_over = false;
  
  while (!game_over) {
    // Clear screen (platform-specific)
    #ifdef _WIN32
        system("cls");
    #else
        system("clear");
    #endif
    
    // Draw the map
    map_.Draw();
    
    // Move the snake
    snake_.Move();
    
    // Check for collisions
    if (rules_.CheckCollision(snake_)) {
      game_over = true;
      break;
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      // Grow the snake
      snake_.Grow();
      
      // Generate new food
      // In a real implementation, this would use a more sophisticated algorithm
      // For now, we'll just place it at a fixed position
      food_.Generate({15, 15});
    }
    
    // Update game state
    rules_.UpdateGameState(snake_, food_, game_over);
    
    // Small delay to control game speed
    usleep(500000);  // 0.5 seconds
  }
  
  std::cout << "Game Over!" << std::endl;
}