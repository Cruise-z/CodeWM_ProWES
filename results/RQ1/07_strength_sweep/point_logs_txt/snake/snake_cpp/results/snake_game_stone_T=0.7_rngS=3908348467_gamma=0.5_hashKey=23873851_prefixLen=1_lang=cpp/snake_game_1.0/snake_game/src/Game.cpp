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
 * Sets up the initial game state.
 */
Game::Game()
    : snake_(),
      food_(),
      map_(),
      rules_(snake_, food_, map_),
      is_game_over_(false),
      is_paused_(false) {
}

/**
 * @brief Runs the main game loop.
 * 
 * This method contains the primary game execution logic, including:
 * - Processing user input
 * - Updating game state
 * - Rendering the game display
 * - Checking for game over conditions
 * 
 * The method continues running until the game reaches a terminal state.
 */
void Game::Run() {
  // Initialize game state
  food_.Generate();
  
  // Main game loop
  while (!is_game_over_) {
    // Process user input (placeholder for actual input handling)
    // In a real implementation, this would handle keyboard input
    
    // Update game state
    snake_.Move();
    
    // Check for collisions
    if (rules_.CheckCollision()) {
      is_game_over_ = true;
      break;
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption()) {
      snake_.Grow();
      food_.Consume();
      food_.Generate();
    }
    
    // Update game state (could include score updates, etc.)
    rules_.UpdateGameState(&is_game_over_, &is_paused_);
    
    // Draw the game (in a real implementation, this would render to screen)
    map_.Draw();
    
    // In a real implementation, this would control game speed
    // For now, we'll just continue the loop
  }
  
  // Game over logic
  std::cout << "Game Over!" << std::endl;
}