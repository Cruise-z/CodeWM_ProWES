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
  // and handle input, rendering, timing, etc.
  
  // Initialize game state
  food_.Generate();
  
  // For demo purposes, run a few iterations
  for (int i = 0; i < 5; ++i) {
    // Move snake
    snake_.Move(Direction::UP);
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      snake_.Grow();
      food_.Generate();
    }
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      std::cout << "Game over! Snake collided." << std::endl;
      break;
    }
    
    // Update game state
    rules_.UpdateGameState(snake_, food_, map_);
    
    // Draw game state (in a real implementation, this would render to screen)
    map_.Draw();
    
    // Brief pause for visibility
    // In a real implementation, this would be handled by a game loop timer
    std::cout << "Step " << i+1 << ": Snake position: (" 
              << snake_.GetPosition()[0].first << ", " 
              << snake_.GetPosition()[0].second << ")" << std::endl;
  }
}