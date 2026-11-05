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
    : snake_(std::pair<int, int>(5, 5)),
      food_(std::pair<int, int>(8, 8)),
      map_(10, 10),
      rules_() {}

void Game::run() {
  std::cout << "Starting Snake Game..." << std::endl;
  
  // Initialize game state
  food_.generate(map_.get_width(), map_.get_height());
  
  // Main game loop
  while (rules_.update_game_state(snake_, food_, map_)) {
    map_.draw();
    
    // In a real implementation, this would handle input and update game state
    // For now, we'll just simulate some movement
    snake_.move(Direction::RIGHT);
    
    // Check for collisions
    if (rules_.check_collision(snake_, map_)) {
      std::cout << "Game Over! Snake collided." << std::endl;
      break;
    }
    
    // Check for food consumption
    if (rules_.check_food_consumption(snake_, food_)) {
      snake_.grow();
      food_.generate(map_.get_width(), map_.get_height());
    }
  }
  
  std::cout << "Game ended." << std::endl;
}