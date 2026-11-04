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
      game_over_(false) {
  // Initialize food position
  food_.Generate();
}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the primary game loop which handles input, updates game state,
 * checks for collisions, and renders the game display. The loop continues
 * until the game ends.
 */
void Game::Run() {
  while (!game_over_) {
    // Clear screen (platform-specific)
    #ifdef _WIN32
      system("cls");
    #else
      system("clear");
    #endif
    
    // Draw the game map
    map_.Draw();
    
    // Draw the snake and food
    // Note: In a real implementation, this would involve rendering logic
    // For now, we'll just show the positions
    
    // Process input (simplified for this example)
    // In a full implementation, this would read keyboard input
    
    // Move the snake
    snake_.Move();
    
    // Check for collisions
    if (rules_.CheckCollision()) {
      game_over_ = true;
      break;
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption()) {
      // Grow the snake
      snake_.Grow();
      
      // Generate new food
      food_.Generate();
    }
    
    // Update game state
    rules_.UpdateGameState(game_over_);
    
    // Small delay to control game speed
    // In a real implementation, this would use proper timing
    #ifdef _WIN32
      Sleep(100);  // Windows sleep in milliseconds
    #else
      usleep(100000);  // Linux sleep in microseconds
    #endif
  }
  
  // Display game over message
  std::cout << "Game Over!" << std::endl;
}