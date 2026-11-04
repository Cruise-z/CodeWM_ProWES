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
      map_(20, 20),  // Default map size
      rules_(map_) {
  // Initialize game components
  food_.Generate(map_);
}

void Game::Run() {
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
    snake_.Move(Direction::kRight);  // Placeholder movement
    
    // Check for collisions
    if (rules_.CheckCollision(snake_)) {
      game_over = true;
      std::cout << "Game Over! Snake collided with itself or boundaries.\n";
      break;
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      snake_.Grow();
      food_.Generate(map_);
    }
    
    // Update game state
    rules_.UpdateGameState(snake_, food_, game_over);
    
    // Brief pause to control game speed
    // In a real implementation, you'd use proper timing mechanisms
    #ifdef _WIN32
      Sleep(500);  // Windows sleep in milliseconds
    #else
      usleep(500000);  // Linux sleep in microseconds
    #endif
  }
}