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
  // Game loop
  while (true) {
    // Draw the game map
    map_.draw();
    
    // Move the snake
    snake_.move();
    
    // Check for collisions
    if (rules_.check_collision(snake_, map_)) {
      std::cout << "Game Over! Snake collided with boundary." << std::endl;
      break;
    }
    
    // Check for food consumption
    if (rules_.check_food_consumption(snake_, food_)) {
      // Grow the snake
      snake_.grow();
      
      // Generate new food
      food_.generate({0, 0}, {19, 19});
    }
    
    // Update game state
    rules_.update_game_state(snake_, food_, map_);
    
    // Add a small delay to control game speed
    // In a real implementation, this would use proper timing mechanisms
    // For now, we'll just add a simple pause
    // This is a placeholder - actual timing would depend on platform
    // usleep(500000); // 0.5 second delay
    
    // For demo purposes, we'll limit iterations
    static int iteration = 0;
    if (++iteration > 20) {
      std::cout << "Game ended after 20 iterations." << std::endl;
      break;
    }
  }
}

}  // namespace snake_game