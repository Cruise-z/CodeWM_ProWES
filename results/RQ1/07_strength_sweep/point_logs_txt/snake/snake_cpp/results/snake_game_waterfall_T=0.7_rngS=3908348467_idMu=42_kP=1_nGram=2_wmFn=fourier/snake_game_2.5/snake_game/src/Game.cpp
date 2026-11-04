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

Game::Game() : is_running_(true) {}

void Game::Run() {
  // Main game loop
  while (is_running_) {
    // Update game state
    rules_.UpdateGameState(&snake_, &food_, map_);
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      is_running_ = false;
      break;
    }
    
    // Check if food was consumed
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      snake_.Grow();
      food_.Consume();
    }
    
    // Generate new food if needed
    if (!food_.IsAvailable()) {
      food_.Generate(map_, snake_);
    }
    
    // Draw the current state of the game
    map_.Draw();
    snake_.GetHead();  // This line is just to satisfy the interface usage
    
    // In a real implementation, this would involve actual input handling
    // and frame rate control
    break;  // Simplified for this example - normally would loop
  }
}