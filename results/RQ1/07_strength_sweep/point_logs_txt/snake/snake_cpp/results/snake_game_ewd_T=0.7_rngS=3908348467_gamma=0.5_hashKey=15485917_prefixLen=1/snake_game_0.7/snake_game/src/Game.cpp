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
Game::Game() {}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the game loop which handles user input, updates game state,
 * checks for collisions, and renders the game display.
 * This method continues until the game ends.
 */
void Game::run() {
    // Initialize game components
    food_.generate();
    
    // Main game loop
    while (true) {
        // Move the snake
        snake_.move();
        
        // Check for collisions or food consumption
        if (!rules_.updateGameState(snake_, food_, map_)) {
            // Game over condition reached
            break;
        }
        
        // In a real implementation, this would handle user input and rendering
        // For now, we just simulate a simple game loop
        std::cout << "Snake position: (" << snake_.getHeadPosition().first 
                  << ", " << snake_.getHeadPosition().second << ")" << std::endl;
        std::cout << "Food position: (" << food_.getPosition().first 
                  << ", " << food_.getPosition().second << ")" << std::endl;
        
        // Small delay to make the output readable
        // In a real implementation, this would be replaced with proper timing
        // and input handling
        break; // For simplicity, we break after one iteration
    }
}