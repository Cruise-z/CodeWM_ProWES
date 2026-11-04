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
#include <chrono>
#include <thread>

namespace snake_game {

Game::Game()
    : snake_(),
      food_(),
      map_(10, 10),
      rules_() {
  // Initialize food at a random position
  food_.generate(map_.get_width(), map_.get_height());
}

void Game::run() {
  std::cout << "Starting Snake Game..." << std::endl;
  
  // Game loop
  while (true) {
    // Clear screen (platform dependent)
    #ifdef _WIN32
        system("cls");
    #else
        system("clear");
    #endif
    
    // Draw the game map
    map_.draw();
    
    // Draw the snake
    std::cout << "Snake length: " << snake_.get_length() << std::endl;
    
    // Draw the food
    if (food_.is_available()) {
      auto food_pos = food_.get_position();
      std::cout << "Food at: (" << food_pos.first << ", " << food_pos.second << ")" << std::endl;
    } else {
      std::cout << "Food consumed!" << std::endl;
    }
    
    // Check for collisions
    if (rules_.check_collision(snake_, map_)) {
      std::cout << "Game Over! Snake collided with boundary." << std::endl;
      break;
    }
    
    // Check if food is consumed
    if (rules_.check_food_consumption(snake_, food_)) {
      // Grow snake
      snake_.grow();
      
      // Generate new food
      food_.generate(map_.get_width(), map_.get_height());
    }
    
    // Move snake
    snake_.move();
    
    // Small delay for visibility
    std::this_thread::sleep_for(std::chrono::milliseconds(500));
  }
}

}  // namespace snake_game