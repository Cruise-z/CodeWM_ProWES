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
Game::Game() {}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the game loop which handles user input, updates game state,
 * checks for collisions, and renders the game.
 */
void Game::run() {
  // Draw the initial state of the map
  map_.draw();
  
  // Main game loop
  while (true) {
    // Move the snake
    snake_.move();
    
    // Generate new food if needed
    food_.generate(map_);
    
    // Check for collisions
    if (rules_.check_collision(snake_, map_)) {
      std::cout << "Game Over! Snake collided.\n";
      break;
    }
    
    // Check for food consumption
    if (rules_.check_food_consumption(snake_, food_)) {
      // Grow the snake when food is consumed
      snake_.grow();
      
      // Consume the food
      food_.consume();
    }
    
    // Update game state
    if (!rules_.update_game_state(snake_, food_, map_)) {
      std::cout << "Game Over!\n";
      break;
    }
    
    // Draw the updated game state
    map_.draw();
    
    // Small delay to control game speed (in a real implementation, this would be more sophisticated)
    // For now, just a simple pause
    #ifdef _WIN32
    Sleep(100);  // Windows sleep
    #else
    usleep(100000);  // Linux sleep (100ms)
    #endif
  }
}