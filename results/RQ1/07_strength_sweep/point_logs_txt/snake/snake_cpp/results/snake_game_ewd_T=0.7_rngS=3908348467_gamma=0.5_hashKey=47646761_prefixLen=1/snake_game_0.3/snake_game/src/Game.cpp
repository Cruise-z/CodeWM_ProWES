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
    : snake_(Point{10, 10}),  // Start snake at center of default 20x20 map
      food_(),
      map_(),
      rules_(map_) {
  // Initialize game components
  food_.Generate(map_);
}

void Game::Run() {
  int32_t score = 0;
  bool game_over = false;
  
  while (!game_over) {
    // Clear screen (platform-specific)
    #ifdef _WIN32
        system("cls");
    #else
        system("clear");
    #endif
    
    // Draw the game state
    map_.Draw();
    snake_.Move();
    food_.Draw(); // Placeholder for drawing food
    
    // Check for collisions
    if (rules_.CheckCollision(snake_)) {
      game_over = true;
      break;
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      snake_.Grow();
      food_.Consume();
      score++;
      
      // Generate new food
      food_.Generate(map_);
    }
    
    // Update game state
    game_over = !rules_.UpdateGameState(snake_, food_, score);
    
    // Small delay for visibility
    #ifdef _WIN32
        Sleep(100);  // Windows sleep in milliseconds
    #else
        usleep(100000);  // Linux sleep in microseconds
    #endif
  }
  
  std::cout << "Game Over! Final Score: " << score << std::endl;
}