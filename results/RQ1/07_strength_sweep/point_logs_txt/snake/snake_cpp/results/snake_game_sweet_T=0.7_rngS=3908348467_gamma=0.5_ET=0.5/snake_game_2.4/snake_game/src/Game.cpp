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
      map_(),
      rules_() {
  // Initialize game state
  food_.generate(10, 10);  // Place initial food at center
}

void Game::run() {
  std::cout << "Starting Snake Game..." << std::endl;
  
  // Main game loop
  while (true) {
    // Draw the current game state
    map_.draw();
    snake_.get_position();  // Access snake position to ensure it's updated
    
    // Check for collisions
    if (rules_.check_collision(
            snake_.get_position(),
            snake_.get_position()[0],  // Head position
            map_.get_bounds())) {
      std::cout << "Game Over! Snake collided with boundary or itself." << std::endl;
      break;
    }
    
    // Check if food was consumed
    if (rules_.check_food_consumption(
            snake_.get_position()[0],  // Head position
            food_.get_position())) {
      // Grow the snake and generate new food
      snake_.grow();
      food_.generate(5, 5);  // Generate new food at fixed position for now
    }
    
    // Move the snake
    snake_.move(Direction::RIGHT);  // Simple movement for demo
    
    // Update game state
    rules_.update_game_state(snake_, food_, map_);
    
    // Small delay to make the game visible
    std::this_thread::sleep_for(std::chrono::milliseconds(500));
  }
}