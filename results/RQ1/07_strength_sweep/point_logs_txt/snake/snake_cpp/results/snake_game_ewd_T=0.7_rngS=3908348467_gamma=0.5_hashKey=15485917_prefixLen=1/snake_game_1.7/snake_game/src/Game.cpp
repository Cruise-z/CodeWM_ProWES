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
    snake_.setPosition({10, 10});  // Start in the middle of the default 20x20 map
    food_.generate(map_);
    
    while (is_running_) {
        // In a real implementation, this would handle input, update, and render
        // For this simplified version, we'll just check basic game rules
        
        // Move the snake (in a real game, this would be driven by user input)
        snake_.move({1, 0});  // Move right for demonstration
        
        // Check for collisions
        if (rules_.checkCollision(snake_)) {
            is_running_ = false;
            break;
        }
        
        // Check for food consumption
        if (rules_.checkFoodConsumption(snake_, food_)) {
            snake_.grow();
            food_.consume();
            food_.generate(map_);
        }
        
        // Update game state
        if (!rules_.updateGameState(snake_, food_)) {
            is_running_ = false;
        }
        
        // In a real game, this would include rendering and input handling
        // For now, we'll just break after one iteration to avoid infinite loop
        break;
    }
}