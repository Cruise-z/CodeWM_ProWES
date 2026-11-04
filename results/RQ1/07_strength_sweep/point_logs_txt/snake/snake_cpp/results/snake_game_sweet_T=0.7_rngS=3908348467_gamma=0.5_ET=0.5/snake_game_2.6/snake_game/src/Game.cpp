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
      map_(),
      rules_() {}

void Game::run() {
  // Initialize game state
  food_.generate(10, 10);  // Generate initial food at center
  
  // Main game loop
  while (true) {
    // Clear screen (platform-specific)
    #ifdef _WIN32
      system("cls");
    #else
      system("clear");
    #endif
    
    // Draw the game state
    map_.draw();
    snake_.move(Direction::RIGHT);  // Move snake for demo purposes
    
    // Update game state based on rules
    rules_.update_game_state(snake_, food_, map_.get_bounds().first, map_.get_bounds().second);
    
    // Check for collisions
    if (rules_.check_collision(snake_.get_position(), map_.get_bounds().first, map_.get_bounds().second)) {
      std::cout << "Game Over!" << std::endl;
      break;
    }
    
    // Check for food consumption
    if (rules_.check_food_consumption(snake_.get_position(), food_.get_position())) {
      snake_.grow();  // Grow snake when food is consumed
      food_.consume();  // Mark food as consumed
      
      // Generate new food at random position
      // In a real implementation, this would be more sophisticated
      food_.generate(5, 5);
    }
    
    // Brief pause to control game speed
    // In a real implementation, this would use proper timing
    for (volatile int i = 0; i < 10000000; ++i) {}
  }
}