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

Game::Game() : Game(10, 10) {}

Game::Game(int width, int height)
    : snake_(std::make_pair(width / 2, height / 2)),
      food_(),
      map_(width, height),
      rules_() {
  // Initialize food at a random position
  food_.generate(map_.get_width(), map_.get_height());
}

void Game::run() {
  const int delay_ms = 500;  // Game speed control
  
  while (true) {
    // Clear screen (platform-specific)
    #ifdef _WIN32
      system("cls");
    #else
      system("clear");
    #endif
    
    // Draw the game map
    map_.draw();
    
    // Move the snake
    snake_.move();
    
    // Check for collisions
    if (rules_.check_collision(snake_, map_)) {
      std::cout << "Game Over! Snake collided with itself or boundaries." << std::endl;
      break;
    }
    
    // Check for food consumption
    if (rules_.check_food_consumption(snake_, food_)) {
      // Grow the snake
      snake_.grow();
      
      // Generate new food
      food_.generate(map_.get_width(), map_.get_height());
    }
    
    // Update game state
    rules_.update_game_state(snake_, food_, map_);
    
    // Small delay to control game speed
    std::this_thread::sleep_for(std::chrono::milliseconds(delay_ms));
  }
}

}  // namespace snake_game