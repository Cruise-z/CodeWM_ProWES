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
    : snake_(std::pair<int, int>(10, 10)),
      food_(std::pair<int, int>(15, 15)),
      map_(20, 20),
      rules_() {}

void Game::run() {
  // Initialize food position
  food_.generate(map_.get_width() - 1, map_.get_height() - 1);
  
  // Main game loop
  while (rules_.update_game_state(snake_, food_, map_)) {
    // Draw the current state
    map_.draw();
    snake_.get_positions();  // This is just to trigger any potential side effects
    
    // Add a small delay to control game speed
    std::this_thread::sleep_for(std::chrono::milliseconds(500));
    
    // Move the snake (in a real implementation, this would be based on input)
    snake_.move(Direction::RIGHT);
    
    // Check for food consumption
    if (rules_.check_food_consumption(snake_, food_)) {
      snake_.grow();
      food_.generate(map_.get_width() - 1, map_.get_height() - 1);
    }
  }
  
  // Game over message
  std::cout << "Game Over!" << std::endl;
}