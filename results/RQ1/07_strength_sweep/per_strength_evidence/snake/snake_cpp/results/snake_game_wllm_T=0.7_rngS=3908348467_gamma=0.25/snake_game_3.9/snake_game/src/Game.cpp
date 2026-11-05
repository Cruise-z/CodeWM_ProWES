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
    : snake_(),
      food_(),
      map_(20, 20),
      rules_() {}

void Game::Run() {
  // Initialize game state
  food_.Generate({10, 10});  // Place initial food
  
  // Simple game loop for demonstration
  // In a real implementation, this would be more sophisticated
  // and handle input, timing, rendering, etc.
  std::cout << "Starting game loop..." << std::endl;
  
  // Move snake once for testing
  snake_.Move(Direction::RIGHT);
  
  // Check collisions
  Position head_pos = snake_.GetHeadPosition();
  bool collision = rules_.CheckCollision(head_pos, map_, snake_);
  
  if (collision) {
    std::cout << "Game over! Collision detected." << std::endl;
    return;
  }
  
  // Check food consumption
  bool food_consumed = rules_.CheckFoodConsumption(head_pos, food_);
  if (food_consumed) {
    snake_.Grow();
    food_.Consume();  // Remove consumed food
    
    // Generate new food at random position
    // For simplicity, placing at fixed position
    food_.Generate({5, 5});
  }
  
  // Draw current state
  map_.Draw();
  
  std::cout << "Game running..." << std::endl;
}