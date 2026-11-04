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
    : snake_(std::pair<int, int>(10, 10)),
      food_(std::pair<int, int>(5, 5)),
      map_(20, 20),
      rules_() {}

void Game::run() {
  // Initialize game state
  food_.generate(map_.get_width(), map_.get_height());
  
  // Game loop
  while (rules_.check_collision(snake_, map_) == false) {
    // Draw the current state
    map_.draw();
    
    // Check if food is consumed
    if (rules_.check_food_consumption(snake_, food_)) {
      // Grow the snake
      snake_.grow();
      
      // Generate new food
      food_.generate(map_.get_width(), map_.get_height());
    }
    
    // Move the snake
    snake_.move(Direction::RIGHT);
    
    // Update game state
    rules_.update_game_state(snake_, food_, map_);
    
    // Small delay to control game speed (can be replaced with actual timing)
    // For now, just a simple pause
    std::cout << "Press Enter to continue..." << std::endl;
    std::cin.get();
  }
  
  std::cout << "Game Over!" << std::endl;
}