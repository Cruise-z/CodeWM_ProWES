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
      map_(10, 10),  // Default map size
      rules_() {}

void Game::run() {
  // Generate initial food
  food_.generate(map_.get_width() - 1, map_.get_height() - 1);
  
  while (rules_.update_game_state(snake_, food_, map_)) {
    // Draw the current state
    map_.draw();
    
    // For demonstration, we'll just print snake and food positions
    std::cout << "Snake position: ";
    auto snake_pos = snake_.get_position();
    for (const auto& pos : snake_pos) {
      std::cout << "(" << pos.first << "," << pos.second << ") ";
    }
    std::cout << std::endl;
    
    std::cout << "Food position: (" 
              << food_.get_position().first << "," 
              << food_.get_position().second << ")" << std::endl;
    
    // Simple input simulation for demo purposes
    // In a real implementation, this would handle actual user input
    std::cout << "Press Enter to continue...";
    std::cin.get();
    
    // Move snake (simple demo: always move right)
    snake_.move(Direction::RIGHT);
    
    // Check for food consumption
    if (rules_.check_food_consumption(snake_, food_)) {
      snake_.grow();
      food_.generate(map_.get_width() - 1, map_.get_height() - 1);
    }
    
    // Check for collisions
    if (rules_.check_collision(snake_, map_)) {
      std::cout << "Game Over! Snake collided." << std::endl;
      break;
    }
  }
}