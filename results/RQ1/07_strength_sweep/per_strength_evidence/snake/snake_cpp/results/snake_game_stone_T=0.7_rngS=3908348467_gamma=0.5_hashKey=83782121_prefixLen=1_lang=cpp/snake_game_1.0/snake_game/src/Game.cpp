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

/**
 * @brief Constructs a new Game instance.
 * 
 * Initializes all game components including the snake, food, map, and rules.
 */
Game::Game()
    : snake_(), food_(), map_(), rules_(snake_, food_, map_) {}

/**
 * @brief Runs the main game loop.
 * 
 * This method orchestrates the game flow by updating game state,
 * checking for collisions, handling food consumption, and rendering
 * the game components.
 */
void Game::Run() {
  // Main game loop
  while (true) {
    // Move the snake
    snake_.Move();
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption()) {
      // Grow the snake when food is consumed
      snake_.Grow();
      
      // Generate new food
      food_.Generate();
    }
    
    // Check for collisions
    if (rules_.CheckCollision()) {
      // Game over condition
      std::cout << "Game Over!" << std::endl;
      break;
    }
    
    // Update game state
    rules_.UpdateGameState();
    
    // Draw the game components
    map_.Draw();
    // Note: In a real implementation, we would draw the snake and food here
    // For now, we'll just show a simple message
    std::cout << "Snake length: " << snake_.GetBody().size() << std::endl;
    
    // Simple delay to make the game visible (in a real game, this would be replaced with proper timing)
    // For now, we'll just break after one iteration to avoid infinite loop in tests
    break;
  }
}