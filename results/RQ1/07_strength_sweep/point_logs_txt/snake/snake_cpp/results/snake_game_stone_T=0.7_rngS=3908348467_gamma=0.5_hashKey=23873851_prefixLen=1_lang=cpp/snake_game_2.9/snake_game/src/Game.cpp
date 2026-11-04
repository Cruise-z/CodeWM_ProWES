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

namespace snake_game {

Game::Game() : is_running_(true) {}

void Game::run() {
  // Main game loop
  while (is_running_) {
    // Move the snake
    snake_.move({0, 1});  // Move up by default
    
    // Check for collisions
    if (rules_.check_collision(snake_, map_)) {
      is_running_ = false;
      break;
    }
    
    // Check for food consumption
    if (rules_.check_food_consumption(snake_, food_)) {
      snake_.grow();
      food_.consume();
    }
    
    // Generate new food if needed
    if (!food_.is_active()) {
      food_.generate(map_, snake_);
    }
    
    // Update game state
    is_running_ = rules_.update_game_state(snake_, food_, map_);
    
    // Draw the game state (in a real implementation, this might be replaced with actual rendering)
    map_.draw();
  }
  
  std::cout << "Game Over!" << std::endl;
}

}  // namespace snake_game