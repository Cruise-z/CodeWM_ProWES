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

Game::Game() : Game(10, 10) {}

Game::Game(int width, int height)
    : snake_(), food_(), map_(width, height), rules_(width, height) {}

void Game::Run() {
  // Initialize game state
  auto bounds = std::make_pair(map_.GetWidth(), map_.GetHeight());
  auto food_position = food_.Generate(bounds);
  
  // Main game loop
  while (true) {
    // Move snake
    snake_.Move(Direction::UP);  // For demo purposes, always move up
    
    // Get new head position
    auto head_position = snake_.GetPosition()[0];
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, head_position)) {
      std::cout << "Game Over! Snake collided.\n";
      break;
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      // Grow snake
      snake_.Grow();
      
      // Generate new food
      food_position = food_.Generate(bounds);
    }
    
    // Update game state
    rules_.UpdateGameState(&snake_, &food_, head_position);
    
    // Draw game state (for demonstration)
    map_.Draw();
    
    // Brief pause for visualization
    // In a real implementation, this would be handled by a game loop timer
    break;  // For demo purposes, exit after one iteration
  }
}