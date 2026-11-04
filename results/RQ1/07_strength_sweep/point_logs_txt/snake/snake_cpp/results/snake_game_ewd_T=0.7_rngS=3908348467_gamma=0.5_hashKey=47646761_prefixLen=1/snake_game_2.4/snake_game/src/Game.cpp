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
    : snake_({{5, 5}}),   // Initialize snake at center of default map
      food_({{10, 10}}),   // Initialize food at some position
      map_(20, 20),        // Default map size
      rules_() {}          // Default rules initialization

void Game::Run() {
  // In a real implementation, this would contain the main game loop
  // For now, we'll just demonstrate the basic orchestration
  
  // Draw the initial state
  map_.Draw();
  
  // Move the snake
  snake_.Move(Direction::kRight);
  
  // Check for collisions
  if (rules_.CheckCollision(snake_, map_)) {
    std::cout << "Game Over! Snake collided.\n";
    return;
  }
  
  // Check for food consumption
  if (rules_.CheckFoodConsumption(snake_, food_)) {
    // Consume the food
    food_.Consume();
    
    // Grow the snake
    snake_.Grow();
    
    // Generate new food
    food_.Generate(map_);
  }
  
  // Update game state
  rules_.UpdateGameState(&snake_, &food_, map_);
}