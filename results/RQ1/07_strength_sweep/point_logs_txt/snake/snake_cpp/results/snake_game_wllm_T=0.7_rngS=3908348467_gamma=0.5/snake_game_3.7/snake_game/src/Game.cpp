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

Game::Game()
    : snake_(Position(5, 5)),
      food_(10, 10),
      map_(10, 10),
      rules_() {
  // Initialize the game with default settings
  // Snake starts at center of the map
  // Food is generated at a random position
  // Map is 10x10
  food_.generate(snake_, map_.get_width(), map_.get_height());
}

void Game::run() {
  // Main game loop
  while (true) {
    // Clear screen (platform-specific)
    #ifdef _WIN32
      system("cls");
    #else
      system("clear");
    #endif
    
    // Draw the game state
    map_.draw();
    snake_.move();
    food_.draw(); // Placeholder for drawing food
    
    // Check for collisions
    if (rules_.check_collision(snake_, map_)) {
      std::cout << "Game Over! Snake collided with itself or the wall." << std::endl;
      break;
    }
    
    // Check if food is consumed
    if (rules_.check_food_consumption(snake_, food_)) {
      snake_.grow();
      food_.generate(snake_, map_.get_width(), map_.get_height());
    }
    
    // Update game state
    rules_.update_game_state(snake_, food_, map_);
    
    // Small delay to control game speed
    std::this_thread::sleep_for(std::chrono::milliseconds(500));
  }
}