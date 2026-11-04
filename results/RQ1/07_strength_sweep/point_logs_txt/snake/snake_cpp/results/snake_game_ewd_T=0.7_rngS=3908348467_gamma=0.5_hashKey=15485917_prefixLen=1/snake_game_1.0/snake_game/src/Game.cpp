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
 * Initializes all game components with default settings.
 */
Game::Game()
    : snake_(),
      food_(),
      map_(),
      rules_(),
      is_running_(true) {
}

/**
 * @brief Runs the main game loop.
 * 
 * This method contains the primary game execution logic,
 * including input handling, game state updates, and rendering.
 */
void Game::run() {
    // Generate initial food
    food_.generate({5, 5});
    
    while (is_running_) {
        // Simple game loop with delay for visibility
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
        
        // Move the snake
        snake_.move();
        
        // Check for collisions
        if (rules_.check_collision(snake_.get_head_position(), map_)) {
            is_running_ = false;
            break;
        }
        
        // Check for food consumption
        if (rules_.check_food_consumption(snake_.get_head_position(), food_)) {
            // Grow the snake
            snake_.grow();
            
            // Generate new food at random position
            // In a real implementation, this would be more sophisticated
            food_.generate({3, 3});
        }
        
        // Update game state
        is_running_ = rules_.update_game_state(snake_, food_, map_);
    }
    
    // Game over message
    std::cout << "Game Over!" << std::endl;
}