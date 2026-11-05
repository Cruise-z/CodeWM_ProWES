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
      map_(),
      rules_() {}

void Game::Run() {
  // Initialize game state
  food_.Generate();
  
  // Simple game loop - in a real implementation this would be more complex
  // and handle input, timing, etc.
  while (true) {
    // Draw the current state
    map_.Draw();
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      std::cout << "Game Over! Snake collided with boundary.\n";
      break;
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      snake_.Grow();
      food_.Consume();
      food_.Generate();
    }
    
    // Move the snake
    // In a real game, this would be controlled by user input
    // For now, we'll just move it right
    snake_.Move(Direction::RIGHT);
    
    // Update game state
    rules_.UpdateGameState(snake_, food_, map_);
    
    // Small delay to make the game visible
    // In a real implementation, this would be handled properly
    break; // Exit after one iteration for simplicity
  }
}