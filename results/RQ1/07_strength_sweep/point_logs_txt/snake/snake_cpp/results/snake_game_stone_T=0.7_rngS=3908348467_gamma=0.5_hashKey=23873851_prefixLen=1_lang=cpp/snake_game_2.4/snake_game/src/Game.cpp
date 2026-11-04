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
      map_(20, 20),
      rules_(map_) {
  // Initialize food at a random position
  food_.generate(map_.get_width() - 1, map_.get_height() - 1);
}

void Game::run() {
  bool game_over = false;
  
  std::cout << "Starting Snake Game..." << std::endl;
  std::cout << "Use WASD keys to control the snake. Press 'q' to quit." << std::endl;
  
  while (!game_over) {
    // Draw the current state of the game
    map_.draw();
    snake_.get_head_position();  // This might be used for drawing
    
    // For demonstration, we'll simulate simple moves
    // In a real implementation, this would handle user input
    snake_.move(Direction::RIGHT);
    
    // Check for collisions
    if (rules_.check_boundary_collision(snake_) || 
        rules_.check_self_collision(snake_)) {
      game_over = true;
      std::cout << "Game Over! Snake collided." << std::endl;
      break;
    }
    
    // Check for food consumption
    if (rules_.check_food_consumption(snake_, food_)) {
      snake_.grow();
      food_.generate(map_.get_width() - 1, map_.get_height() - 1);
      std::cout << "Food consumed! Snake grew." << std::endl;
    }
    
    // Update game state
    rules_.update_game_state(snake_, food_, game_over);
    
    // Brief pause to slow down the game loop for visualization
    // In a real implementation, this would be replaced with proper timing
    #ifdef _WIN32
    Sleep(500);  // Windows sleep in milliseconds
    #else
    usleep(500000);  // Linux sleep in microseconds
    #endif
  }
}