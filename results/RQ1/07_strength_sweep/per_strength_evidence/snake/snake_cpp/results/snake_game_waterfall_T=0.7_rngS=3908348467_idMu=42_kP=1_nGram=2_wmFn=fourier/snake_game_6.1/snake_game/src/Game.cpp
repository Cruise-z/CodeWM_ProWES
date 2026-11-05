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

Game::Game() : is_running_(true) {
  // Game components are initialized through their constructors
  // No additional initialization needed here
}

Game::~Game() = default;

void Game::Run() {
  // Main game loop
  while (is_running_) {
    // Process input (in a real implementation, this would read actual input)
    // For now, we'll just simulate a move
    
    // Move the snake
    snake_.Move(Direction::kUp);
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      is_running_ = false;
      break;
    }
    
    // Check if food is consumed
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      // Grow the snake
      snake_.Grow();
      
      // Generate new food
      food_.Generate(map_);
    }
    
    // Update game state
    rules_.UpdateGameState(&snake_, &food_, &map_);
    
    // Draw the map
    map_.Draw();
    
    // In a real implementation, we would add a delay here to control game speed
    // std::this_thread::sleep_for(std::chrono::milliseconds(500));
  }
}