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
      food_(/* default constructor handles random positioning */),
      map_(),
      rules_(map_) {
  // Initialize game components
  // Food is generated in the default constructor
}

void Game::run() {
  // Game loop
  while (true) {
    // Draw the current game state
    map_.draw();
    snake_.draw();  // Assuming Snake has a draw method
    food_.draw();   // Assuming Food has a draw method
    
    // Check for collisions
    if (rules_.check_collision(snake_)) {
      std::cout << "Game Over! Snake collided with itself or boundaries." << std::endl;
      break;
    }
    
    // Check for food consumption
    bool food_consumed = rules_.check_food_consumption(snake_, food_);
    rules_.update_game_state(snake_, food_, food_consumed);
    
    // Move the snake
    // In a real implementation, this might be controlled by input
    snake_.move(Direction::RIGHT);  // Default movement for demo
    
    // Small delay to control game speed
    std::this_thread::sleep_for(std::chrono::milliseconds(500));
  }
}