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
    : snake_(std::make_pair(10, 10)),
      food_(std::make_pair(15, 15)),
      map_(20, 20),
      rules_() {}

void Game::run() {
  // Initialize game state
  food_.generate(map_.get_width(), map_.get_height());
  
  // Simple game loop
  while (true) {
    // Draw the game state
    map_.draw();
    snake_.move();
    
    // Check if food is consumed
    if (rules_.check_food_consumption(snake_, food_)) {
      snake_.grow();
      food_.generate(map_.get_width(), map_.get_height());
    }
    
    // Check for collisions
    if (rules_.check_collision(snake_, map_)) {
      std::cout << "Game Over!" << std::endl;
      break;
    }
    
    // Update game state
    if (!rules_.update_game_state(snake_, food_, map_)) {
      std::cout << "Game Over!" << std::endl;
      break;
    }
    
    // Small delay for visualization
    // In a real implementation, this would be replaced with proper timing
    // For now, we just break after one iteration for simplicity
    break;
  }
}