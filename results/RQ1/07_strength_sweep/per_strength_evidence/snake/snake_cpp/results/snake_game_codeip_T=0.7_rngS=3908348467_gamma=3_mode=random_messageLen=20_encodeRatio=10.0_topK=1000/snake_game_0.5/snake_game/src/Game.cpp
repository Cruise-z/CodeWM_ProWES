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
  food_.generate();
}

void Game::run() {
  bool game_running = true;
  
  while (game_running) {
    // Clear screen (platform-specific)
    #ifdef _WIN32
      system("cls");
    #else
      system("clear");
    #endif
    
    // Draw game elements
    map_.draw();
    snake_.move();
    food_.draw();  // Assuming Food has a draw method
    
    // Check for collisions
    if (rules_.check_collision(snake_, map_)) {
      std::cout << "Game Over! Snake collided with itself or boundary." << std::endl;
      game_running = false;
      break;
    }
    
    // Check for food consumption
    if (rules_.check_food_consumption(snake_, food_)) {
      snake_.grow();
      food_.generate();
    }
    
    // Update game state
    game_running = rules_.update_game_state(snake_, food_, map_);
    
    // Small delay to control game speed
    // In a real implementation, you might use sleep or a game loop timer
    // For simplicity, we'll just pause briefly
    #ifdef _WIN32
      Sleep(100);  // Windows sleep in milliseconds
    #else
      usleep(100000);  // Linux sleep in microseconds
    #endif
  }
}