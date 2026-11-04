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
      is_running_(true) {
    // Initialize the food at a random position
    food_.generate(map_.getWidth(), map_.getHeight());
}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the primary game loop which handles user input, updates
 * game state, and renders the game. This method continues until
 * the game ends according to the defined rules.
 */
void Game::run() {
    while (is_running_) {
        // In a real implementation, this would handle user input
        // For now, we'll just move the snake forward
        
        // Move the snake
        snake_.move();
        
        // Check for collisions
        if (rules_.checkCollision(snake_, map_)) {
            is_running_ = false;
            break;
        }
        
        // Check for food consumption
        if (rules_.checkFoodConsumption(snake_, food_)) {
            // Grow the snake
            snake_.grow();
            
            // Generate new food
            food_.generate(map_.getWidth(), map_.getHeight());
        }
        
        // Update game state
        is_running_ = rules_.updateGameState(snake_, food_, map_);
        
        // Draw the current state
        map_.draw();
        
        // Small delay to control game speed
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
    }
    
    // Game over message
    std::cout << "Game Over!" << std::endl;
}