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
    : snake_(Point(5, 5)),
      food_(10, 10),
      map_(10, 10),
      rules_() {
}

void Game::Run() {
  // Initialize game state
  food_.Generate(snake_);
  
  // Main game loop
  while (true) {
    // Draw the game state
    map_.Draw();
    snake_.Move(Direction::UP);  // Example movement
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      std::cout << "Game Over!" << std::endl;
      break;
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      snake_.Grow();
      food_.Generate(snake_);
    }
    
    // Update game state
    rules_.UpdateGameState(snake_, food_, map_);
    
    // Simple delay to control game speed (for demonstration)
    // In a real implementation, this would be replaced with proper timing
    // For now, we'll just break after one iteration to prevent infinite loop
    break;
  }
}