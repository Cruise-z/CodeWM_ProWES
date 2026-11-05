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
      map_(),
      rules_(),
      game_over_(false) {
  // Initialize food at a valid position
  food_.generate(snake_, map_);
}

void Game::run() {
  while (!game_over_) {
    // Draw the current state of the game
    map_.draw();
    snake_.move();
    
    // Check for collisions
    if (rules_.check_collision(snake_, map_)) {
      game_over_ = true;
      break;
    }
    
    // Check for food consumption
    if (rules_.check_food_consumption(snake_, food_)) {
      snake_.grow();
      food_.consume();
      food_.generate(snake_, map_);
    }
    
    // Update game state
    rules_.update_game_state(snake_, food_, map_, game_over_);
    
    // Small delay to control game speed (for terminal-based display)
    // In a real implementation, this would be replaced with proper timing
    // For now, we'll just add a simple pause
    std::cout << "Press Enter to continue...";
    std::cin.get();
  }
  
  std::cout << "Game Over!" << std::endl;
}