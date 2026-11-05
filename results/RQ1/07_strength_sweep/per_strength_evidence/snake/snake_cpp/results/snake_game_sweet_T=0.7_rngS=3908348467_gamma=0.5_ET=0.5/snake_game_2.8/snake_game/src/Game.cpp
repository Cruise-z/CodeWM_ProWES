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
      rules_() {}

void Game::run() {
  // Generate initial food
  food_.generate(map_.get_width() - 1, map_.get_height() - 1);
  
  while (rules_.update_game_state(snake_, food_, map_)) {
    // Draw the current state
    map_.draw();
    
    // Move the snake
    snake_.move(Direction::RIGHT);  // For demo purposes, always move right
    
    // Check if food was consumed
    if (rules_.check_food_consumption(snake_, food_)) {
      // Grow the snake
      snake_.grow();
      
      // Generate new food
      food_.generate(map_.get_width() - 1, map_.get_height() - 1);
    }
    
    // Check for collisions
    if (rules_.check_collision(snake_, map_)) {
      std::cout << "Game Over! Snake collided." << std::endl;
      break;
    }
    
    // Brief pause for visualization
    // In a real implementation, this would be replaced with proper timing
    // For now, we'll just print the snake's position
    auto position = snake_.get_position();
    std::cout << "Snake position: ";
    for (const auto& segment : position) {
      std::cout << "(" << segment.first << "," << segment.second << ") ";
    }
    std::cout << std::endl;
  }
}