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

Game::Game() : Game(20, 20) {}

Game::Game(int width, int height)
    : map_(width, height), snake_(), food_(), rules_() {}

void Game::Run() {
  // Initialize game state
  food_.Generate(map_.GetWidth() - 1, map_.GetHeight() - 1);
  
  // Main game loop
  while (rules_.UpdateGameState(snake_, food_, map_)) {
    // In a real implementation, this might handle input, rendering, etc.
    // For now, we'll just process one step of the game logic
    
    // Move the snake
    snake_.Move(Direction::kUp);  // Default direction, in a real game this would come from input
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      // Grow the snake when it eats food
      snake_.Grow();
      
      // Generate new food
      food_.Generate(map_.GetWidth() - 1, map_.GetHeight() - 1);
    }
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      // Game over logic would go here
      break;
    }
    
    // Draw the current state (placeholder for UI)
    map_.Draw();
  }
}