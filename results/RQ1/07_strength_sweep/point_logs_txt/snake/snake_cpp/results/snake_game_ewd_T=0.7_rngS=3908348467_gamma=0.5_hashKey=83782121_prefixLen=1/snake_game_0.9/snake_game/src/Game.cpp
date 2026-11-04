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
      map_(20, 20),  // Default map size
      rules_(),
      is_game_over_(false) {
  // Initialize food position
  food_.Generate(map_);
}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the game loop which includes updating game state, checking
 * collisions, processing food consumption, and rendering the game.
 * The loop continues until the game is over.
 */
void Game::Run() {
  std::cout << "Starting Snake Game..." << std::endl;
  
  // Main game loop
  while (!is_game_over_) {
    // Clear screen (simple approach)
    std::cout << "\033[2J\033[1;1H";
    
    // Draw the game map
    map_.Draw();
    
    // Move the snake
    snake_.Move();
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      is_game_over_ = true;
      break;
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      // Grow the snake
      snake_.Grow();
      
      // Consume the food
      food_.Consume();
      
      // Generate new food
      food_.Generate(map_);
    }
    
    // Update game state
    rules_.UpdateGameState(snake_, food_, map_, is_game_over_);
    
    // Brief pause to control game speed
    // In a real implementation, this would be replaced with proper timing
    #ifdef _WIN32
      Sleep(500);  // Windows sleep in milliseconds
    #else
      usleep(500000);  // Linux sleep in microseconds
    #endif
  }
  
  // Game over message
  std::cout << "Game Over! Thanks for playing." << std::endl;
}