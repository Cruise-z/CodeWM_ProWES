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
    : snake_(Point{5, 5}),
      food_(map_.get_width(), map_.get_height()),
      map_(10, 10),
      rules_() {
}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the game loop which includes updating game state, handling
 * user input, rendering the game, and checking for game end conditions.
 * This method continues until the game ends.
 */
void Game::run() {
    // Initialize food position
    food_.generate(snake_.get_body(), map_.get_width(), map_.get_height());
    
    while (true) {
        // Draw the current state of the game
        map_.draw();
        
        // Move the snake
        snake_.move();
        
        // Check for food consumption
        if (rules_.check_food_consumption(snake_, food_)) {
            // Grow the snake
            snake_.grow();
            
            // Generate new food
            food_.generate(snake_.get_body(), map_.get_width(), map_.get_height());
        }
        
        // Update game state and check for collisions
        if (!rules_.update_game_state(snake_, food_, map_)) {
            // Game over
            std::cout << "Game Over!" << std::endl;
            break;
        }
    }
}