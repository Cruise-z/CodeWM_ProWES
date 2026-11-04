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
    : snake_(Position(10, 10)),  // Initialize snake at center of default map
      food_(Position(5, 5)),     // Initialize food at fixed position
      map_(20, 20),              // Create default 20x20 map
      rules_() {}                 // Initialize rules engine

void Game::run() {
  // Draw initial game state
  map_.draw();
  std::cout << "Snake length: " << snake_.get_length() << std::endl;
  
  // Simple game loop for demonstration
  // In a real implementation, this would handle input, timing, etc.
  snake_.move(Direction::RIGHT);
  snake_.move(Direction::RIGHT);
  
  // Check if food is consumed
  if (rules_.check_food_consumption(snake_, food_)) {
    snake_.grow();
    food_.consume();
    food_.generate(snake_, map_.get_width(), map_.get_height());
  }
  
  // Update game state
  if (!rules_.update_game_state(snake_, food_, map_)) {
    std::cout << "Game Over!" << std::endl;
    return;
  }
  
  // Draw updated game state
  map_.draw();
  std::cout << "Snake length: " << snake_.get_length() << std::endl;
}