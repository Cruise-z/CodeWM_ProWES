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
    : snake_(),
      food_(),
      map_(20, 20),
      rules_(map_) {
}

void Game::run() {
  // Initialize game state
  snake_.set_position({10, 10});
  food_.generate();
  
  // Simple game loop
  while (true) {
    // Draw the current state
    map_.draw();
    snake_.get_head_position();  // This might be used for drawing
    food_.get_position();        // This might be used for drawing
    
    // Check for collisions
    if (rules_.check_collision(snake_)) {
      std::cout << "Game Over! Snake collided." << std::endl;
      break;
    }
    
    // Check for food consumption
    if (rules_.check_food_consumption(snake_, food_)) {
      snake_.grow();
      food_.generate();
    }
    
    // Move the snake (for demo purposes, moving right)
    snake_.move(Direction::RIGHT);
    
    // Small delay to control game speed
    std::this_thread::sleep_for(std::chrono::milliseconds(500));
  }
}