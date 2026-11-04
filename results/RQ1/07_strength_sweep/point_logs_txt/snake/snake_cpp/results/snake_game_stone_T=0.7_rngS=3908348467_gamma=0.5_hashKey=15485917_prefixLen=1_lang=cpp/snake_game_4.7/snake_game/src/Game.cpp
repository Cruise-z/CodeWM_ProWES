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
 * @brief Constructs a new Game object.
 * 
 * Initializes all game components including the snake, food, map, and rules.
 */
Game::Game()
    : snake_(), food_(), map_(), rules_() {}

/**
 * @brief Runs the main game loop.
 * 
 * This method orchestrates the game execution by repeatedly calling
 * the update cycle until the game ends.
 */
void Game::Run() {
  // Initialize the game state
  food_.Generate();
  
  // Main game loop
  while (rules_.UpdateGameState(&snake_, &food_, map_)) {
    // In a real implementation, this would handle input, render the frame,
    // and manage timing. For now, we just simulate the update cycle.
    
    // Move the snake
    snake_.Move();
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      break; // End the game if collision occurs
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      // Consume the food
      food_.Consume();
      
      // Make the snake grow
      snake_.Grow();
      
      // Generate new food
      food_.Generate();
    }
    
    // Draw the map (in a real implementation, this would render the graphics)
    map_.Draw();
    
    // Small delay to control game speed (simulated)
    // In a real game, this would use proper timing mechanisms
  }
  
  std::cout << "Game Over!" << std::endl;
}