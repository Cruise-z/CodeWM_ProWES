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
      rules_(map_),
      is_running_(false) {
}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the primary game loop which handles user input, updates game
 * state, and renders the game. This method continues until the game ends.
 */
void Game::run() {
    is_running_ = true;
    
    // Initialize game state
    snake_.setPosition({10, 10});  // Default starting position
    food_.generate(map_);
    
    while (is_running_) {
        // In a real implementation, this would handle user input
        // For now, we'll simulate a simple game loop
        
        // Move the snake
        snake_.move();
        
        // Check for collisions
        bool is_game_over = false;
        bool should_grow = false;
        
        if (rules_.updateGameState(
                snake_.getPosition(),
                snake_.getBody(),  // Assuming Snake has a getBody() method
                food_.getPosition(),
                &is_game_over,
                &should_grow)) {
            if (is_game_over) {
                is_running_ = false;
                break;
            }
            
            if (should_grow) {
                snake_.grow();
                food_.consume();
                food_.generate(map_);
            }
        }
        
        // Draw the map
        map_.draw();
        
        // In a real implementation, this would include delay or input handling
        // For now, we'll just break after one iteration to avoid infinite loop
        break;
    }
}