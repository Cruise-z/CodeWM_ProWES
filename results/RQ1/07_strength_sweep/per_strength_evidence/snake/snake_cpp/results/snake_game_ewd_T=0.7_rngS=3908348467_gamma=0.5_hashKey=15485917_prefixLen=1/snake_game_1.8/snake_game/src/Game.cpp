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
 * Initializes all game components with default settings.
 */
Game::Game()
    : snake_(),
      food_(),
      map_(),
      rules_(map_),
      is_running_(false) {}

/**
 * @brief Runs the main game loop.
 * 
 * This method orchestrates the game execution, calling appropriate
 * methods on game components to update state and handle events.
 */
void Game::run() {
    is_running_ = true;
    
    // Initialize game state
    snake_.setPosition({10, 10});  // Start position
    food_.generate(map_);
    
    while (is_running_) {
        // In a real implementation, this would handle input, update state,
        // check collisions, and render the game
        
        // For now, we'll just demonstrate the flow
        std::cout << "Game running..." << std::endl;
        
        // Simple demonstration of game flow
        snake_.move({0, 1});  // Move up
        rules_.updateGameState(snake_, food_);
        
        // Check for collisions
        if (rules_.checkCollision(snake_)) {
            is_running_ = false;
            std::cout << "Game Over! Collision detected." << std::endl;
        }
        
        // Check for food consumption
        if (rules_.checkFoodConsumption(snake_, food_)) {
            snake_.grow();
            food_.consume();
            food_.generate(map_);
        }
        
        // Break after a few iterations for demo purposes
        static int count = 0;
        if (++count > 5) {
            is_running_ = false;
        }
    }
}