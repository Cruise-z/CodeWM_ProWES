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
      food_(snake_),
      map_(),
      rules_() {}

void Game::run() {
  // Game loop
  while (rules_.is_running()) {
    // Clear screen (platform-specific)
    #ifdef _WIN32
        system("cls");
    #else
        system("clear");
    #endif

    // Draw the game map
    map_.draw();
    
    // Draw the food
    std::cout << "Food at: (" << food_.get_position().x << ", " 
              << food_.get_position().y << ")" << std::endl;
    
    // Draw the snake
    std::cout << "Snake length: " << snake_.get_length() << std::endl;
    
    // Move the snake
    snake_.move();
    
    // Check for collisions
    if (rules_.check_collision(snake_, map_)) {
      rules_.set_running(false);
      std::cout << "Game Over! Snake collided." << std::endl;
      break;
    }
    
    // Check for food consumption
    if (rules_.check_food_consumption(snake_, food_)) {
      // Grow the snake
      snake_.grow();
      
      // Generate new food
      food_.generate(snake_);
    }
    
    // Update game state
    rules_.update_game_state(snake_, food_, map_);
    
    // Small delay to control game speed
    std::this_thread::sleep_for(std::chrono::milliseconds(500));
  }
}

}  // namespace snake_game