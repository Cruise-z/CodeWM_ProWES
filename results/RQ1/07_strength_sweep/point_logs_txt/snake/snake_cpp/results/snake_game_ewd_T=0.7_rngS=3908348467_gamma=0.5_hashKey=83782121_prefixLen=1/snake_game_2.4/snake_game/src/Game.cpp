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
 * Initializes all game components including the snake, food,
 * map, and rules.
 */
Game::Game() {}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the game loop which handles input, updates game state,
 * renders the game, and checks for game over conditions.
 */
void Game::run() {
    // Main game loop
    while (rules_.update_game_state(snake_, food_, map_)) {
        // In a full implementation, this would handle input, render, and sleep
        // For now, we'll just simulate a simple tick
        
        // Move the snake
        snake_.move();
        
        // Draw the map (in a real implementation, this might clear screen and redraw)
        map_.draw();
        
        // Check if snake ate food
        if (rules_.check_food_consumption(snake_, food_)) {
            // Grow the snake
            snake_.grow();
            
            // Generate new food
            food_.generate();
        }
        
        // Check for collisions
        if (rules_.check_collision(snake_, map_)) {
            // Game over logic would go here
            break;
        }
    }
    
    std::cout << "Game Over!" << std::endl;
}