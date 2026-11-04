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
    : snake_(), food_(), map_(), rules_(snake_, food_, map_) {}

void Game::run() {
  // Main game loop
  while (true) {
    // Draw the game state
    map_.draw();
    
    // Move the snake
    snake_.move();
    
    // Generate new food if needed
    food_.generate();
    
    // Check for collisions
    if (rules_.check_collision()) {
      std::cout << "Game Over! Snake collided." << std::endl;
      break;
    }
    
    // Check for food consumption
    if (rules_.check_food_consumption()) {
      // Grow the snake when it eats food
      snake_.grow();
      
      // Consume the food
      food_.consume();
    }
    
    // Update game state
    rules_.update_game_state();
    
    // Add a small delay to control game speed
    // In a real implementation, this would use proper timing
    // For now, we'll just add a simple pause
    // This is a placeholder - actual implementation would use sleep or similar
    // std::this_thread::sleep_for(std::chrono::milliseconds(500));
  }
}