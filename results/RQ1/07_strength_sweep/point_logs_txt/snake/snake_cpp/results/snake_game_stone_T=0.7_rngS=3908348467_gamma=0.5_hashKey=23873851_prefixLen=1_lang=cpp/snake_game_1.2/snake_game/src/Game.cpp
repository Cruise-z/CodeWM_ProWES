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
 * @brief Construct a new Game object.
 * 
 * Initializes all game components including the snake, food, map, and rules.
 * Sets up the initial game state.
 */
Game::Game()
    : snake_(),
      food_(),
      map_(),
      rules_(),
      game_over_(false) {}

/**
 * @brief Run the main game loop.
 * 
 * Executes the game loop which handles input, updates game state,
 * checks collisions, and renders the game.
 * 
 * This method continues running until the game ends.
 */
void Game::run() {
  // Initialize game state
  std::cout << "Starting Snake Game..." << std::endl;
  map_.draw();
  
  // Main game loop
  while (!game_over_) {
    // In a real implementation, this would handle input
    // For now, we'll just move the snake
    snake_.move();
    
    // Update game state based on rules
    game_over_ = !rules_.update_game_state(snake_, food_, map_);
    
    // Draw the current game state
    map_.draw();
    
    // Check for food consumption
    if (rules_.check_food_consumption(snake_, food_)) {
      snake_.grow();
      food_.consume();
      food_.generate();
    }
    
    // Check for collisions
    if (rules_.check_collision(snake_, map_)) {
      game_over_ = true;
    }
  }
  
  std::cout << "Game Over!" << std::endl;
}