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

Game::Game()
    : snake_(),
      food_(),
      map_(),
      rules_() {
  // Initialize the game map with default boundaries
  map_.set_boundaries({0, 0}, {19, 19});
  
  // Generate initial food
  food_.generate({0, 0}, {19, 19});
}

void Game::run() {
  // Main game loop
  while (true) {
    // Draw the current game state
    map_.draw();
    snake_.move();
    
    // Check for collisions
    if (rules_.check_collision(snake_, map_)) {
      std::cout << "Game Over! Snake collided with boundary." << std::endl;
      break;
    }
    
    // Check if snake ate food
    if (rules_.check_food_consumption(snake_, food_)) {
      // Grow the snake
      snake_.grow();
      
      // Generate new food
      food_.generate({0, 0}, {19, 19});
    }
    
    // Update game state
    rules_.update_game_state(snake_, food_, map_);
    
    // Small delay to control game speed (in a real implementation,
    // you might use sleep or a game timer)
    // For now, just continue the loop
  }
}

}  // namespace snake_game