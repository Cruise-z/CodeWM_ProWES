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
    : snake_(), food_(), map_(), rules_() {}

void Game::Run() {
  // Simple game loop for demonstration
  // In a real implementation, this would likely be more complex
  // and might involve input handling, timing, etc.
  
  // Initialize game state
  food_.Generate();
  
  // For demo purposes, run a few iterations
  for (int i = 0; i < 5; ++i) {
    // Move snake
    snake_.Move(Direction::UP);
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      snake_.Grow();
      food_.Consume();
      food_.Generate();
    }
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      std::cout << "Game Over! Snake collided." << std::endl;
      break;
    }
    
    // Update game state
    rules_.UpdateGameState(&snake_, &food_, map_);
    
    // Draw the current state
    map_.Draw();
    
    // Display snake position
    auto positions = snake_.GetPosition();
    std::cout << "Snake position: ";
    for (const auto& pos : positions) {
      std::cout << "(" << pos.first << "," << pos.second << ") ";
    }
    std::cout << std::endl;
    
    // Display food position
    auto food_pos = food_.GetPosition();
    std::cout << "Food position: (" << food_pos.first << "," << food_pos.second << ")" << std::endl;
    
    std::cout << "---" << std::endl;
  }
}