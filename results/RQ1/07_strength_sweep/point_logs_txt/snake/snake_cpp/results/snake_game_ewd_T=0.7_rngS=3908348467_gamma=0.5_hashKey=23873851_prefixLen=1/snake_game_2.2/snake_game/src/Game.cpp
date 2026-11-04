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
    : snake_({width / 2, height / 2}),
      food_({width / 2 + 1, height / 2}),
      map_(width, height),
      rules_() {}

void Game::run() {
  std::cout << "Starting Snake Game..." << std::endl;
  
  // Initial draw
  map_.draw();
  snake_.get_positions();  // Force evaluation to avoid unused warning
  food_.get_position();    // Force evaluation to avoid unused warning
  
  // Simple game loop
  while (true) {
    // Move the snake
    snake_.move();
    
    // Check for collisions
    if (rules_.check_collision(snake_, map_)) {
      std::cout << "Game Over! Snake collided." << std::endl;
      break;
    }
    
    // Check for food consumption
    if (rules_.check_food_consumption(snake_, food_)) {
      // Grow the snake
      snake_.grow();
      
      // Generate new food
      food_.generate(map_.get_width() - 1, map_.get_height() - 1);
    }
    
    // Update game state
    if (!rules_.update_game_state(snake_, food_, map_)) {
      std::cout << "Game Over!" << std::endl;
      break;
    }
    
    // Draw the updated game state
    map_.draw();
    
    // Small delay to control game speed
    std::this_thread::sleep_for(std::chrono::milliseconds(500));
  }
}

}  // namespace snake_game