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
 * @brief Constructs a new Game instance with default components.
 * 
 * Initializes all game components including the snake, food, map, and rules.
 * Sets up the initial game state.
 */
Game::Game()
    : snake_(),
      food_(),
      map_(20, 20),
      rules_() {
    // Generate initial food position
    food_.generate(map_.get_width(), map_.get_height());
}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the primary game loop which handles input, updates game state,
 * checks for collisions, and renders the game.
 * 
 * @throws std::exception If an error occurs during game execution
 */
void Game::run() {
    bool game_over = false;
    
    while (!game_over) {
        // Draw the current game state
        map_.draw();
        snake_.move();
        
        // Check for food consumption
        if (rules_.check_food_consumption(snake_, food_)) {
            // Grow the snake when food is consumed
            snake_.grow();
            
            // Generate new food at a different position
            food_.generate(map_.get_width(), map_.get_height());
        }
        
        // Update game state (check collisions, etc.)
        rules_.update_game_state(snake_, food_, map_, game_over);
        
        // Simple delay to control game speed (in a real implementation, 
        // this might be replaced with proper timing mechanisms)
        // For now, we just print a message to indicate the loop continues
        std::cout << "Game running... Press Ctrl+C to exit." << std::endl;
    }
    
    std::cout << "Game Over!" << std::endl;
}