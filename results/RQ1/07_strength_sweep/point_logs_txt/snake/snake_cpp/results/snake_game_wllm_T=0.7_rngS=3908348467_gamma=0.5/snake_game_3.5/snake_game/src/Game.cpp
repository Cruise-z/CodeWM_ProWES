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
    : snake_(Position{10, 10}),
      food_(map_),
      rules_() {}

void Game::run() {
  // Initialize the game state
  food_.generate(map_, snake_);
  
  // Main game loop
  while (rules_.is_running_) {
    // Clear screen (platform-specific)
    #ifdef _WIN32
      system("cls");
    #else
      system("clear");
    #endif
    
    // Draw the game elements
    map_.draw();
    snake_.draw(); // Assuming Snake has a draw method
    food_.draw();  // Assuming Food has a draw method
    
    // Get user input for direction (simplified for now)
    char input;
    std::cin.get(input);
    
    // Process input to update snake direction
    Position direction{0, 0};
    switch (input) {
      case 'w': direction = {0, -1}; break;
      case 's': direction = {0, 1}; break;
      case 'a': direction = {-1, 0}; break;
      case 'd': direction = {1, 0}; break;
      default: break;
    }
    
    // Move the snake
    snake_.move(direction);
    
    // Check for collisions
    if (rules_.check_collision(snake_, map_)) {
      rules_.is_running_ = false;
      break;
    }
    
    // Check for food consumption
    if (rules_.check_food_consumption(snake_, food_)) {
      snake_.grow();
      food_.consume();
      food_.generate(map_, snake_);
    }
    
    // Update game state
    rules_.update_game_state(snake_, food_, map_);
    
    // Brief pause to control game speed
    usleep(200000); // 0.2 seconds
  }
  
  // Game over message
  std::cout << "Game Over!" << std::endl;
}