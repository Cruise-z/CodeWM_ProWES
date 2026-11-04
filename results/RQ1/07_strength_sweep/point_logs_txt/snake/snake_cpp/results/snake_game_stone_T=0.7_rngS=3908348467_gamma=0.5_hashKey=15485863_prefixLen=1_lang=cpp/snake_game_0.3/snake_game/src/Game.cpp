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
#include <chrono>
#include <thread>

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
      rules_(),
      game_over_(false) {
}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the game loop which includes updating game state, handling input,
 * rendering the game, and checking for game over conditions.
 * 
 * @note This method blocks until the game ends.
 */
void Game::run() {
    // Initialize game state
    food_.generate();
    
    // Main game loop
    while (!game_over_) {
        // Process input (placeholder - in a real implementation, this would handle user input)
        // For now, we'll just move the snake forward
        
        // Move the snake
        snake_.move();
        
        // Check for collisions
        if (rules_.check_collision(snake_, map_)) {
            game_over_ = true;
            break;
        }
        
        // Check for food consumption
        if (rules_.check_food_consumption(snake_, food_)) {
            // Grow the snake
            snake_.grow();
            
            // Generate new food
            food_.generate();
        }
        
        // Update game state
        game_over_ = !rules_.update_game_state(snake_, food_, map_);
        
        // Draw the game state
        map_.draw();
        
        // Small delay to control game speed
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
    }
    
    // Game over - display final message
    std::cout << "Game Over!" << std::endl;
}