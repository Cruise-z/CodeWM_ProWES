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
#include <stdexcept>

/**
 * @brief Constructs a new Game instance.
 * 
 * Initializes all game components including the snake, food, map, and rules.
 */
Game::Game() {}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the game loop which includes updating game state, handling
 * input, rendering the game, and checking for game over conditions.
 * 
 * @throws std::exception if an error occurs during game execution
 */
void Game::run() {
  // Initialize game components
  snake_.move();
  food_.generate();
  map_.draw();
  
  // Main game loop
  while (true) {
    // In a real implementation, this would handle input, update state,
    // check collisions, and render. For now, we'll just demonstrate
    // the coordination between components.
    
    // Check for collisions
    if (rules_.check_collision(snake_, map_)) {
      std::cout << "Game Over! Snake collided with something." << std::endl;
      break;
    }
    
    // Check if food was consumed
    if (rules_.check_food_consumption(snake_, food_)) {
      // Grow the snake
      snake_.grow();
      
      // Generate new food
      food_.consume();
      food_.generate();
      
      // Update game state
      if (!rules_.update_game_state(snake_, food_, map_)) {
        std::cout << "Game Over! Unable to update game state." << std::endl;
        break;
      }
    }
    
    // Draw the current state
    map_.draw();
    
    // For demo purposes, we'll break after one iteration
    // In a full implementation, this would continue until game over
    break;
  }
}