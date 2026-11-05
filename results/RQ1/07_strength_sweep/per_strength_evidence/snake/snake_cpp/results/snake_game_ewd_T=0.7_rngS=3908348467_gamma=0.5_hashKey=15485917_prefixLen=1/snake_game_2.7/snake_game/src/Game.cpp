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
      is_running_(false) {
}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the primary game loop which handles user input, updates
 * game state, and renders the game. This method continues until
 * the game ends.
 */
void Game::run() {
    is_running_ = true;
    
    // Initialize game state
    snake_.set_position({10, 10});  // Start position
    snake_.set_direction(Direction::RIGHT);
    
    // Generate initial food
    food_.generate(map_.get_width(), map_.get_height(), snake_);
    
    while (is_running_) {
        // In a real implementation, this would handle input and update game state
        // For this simplified version, we'll just move the snake and check rules
        
        // Move the snake
        snake_.move();
        
        // Check for food consumption
        if (rules_.check_food_consumption(snake_, food_)) {
            // Grow the snake
            snake_.grow();
            
            // Generate new food
            food_.generate(map_.get_width(), map_.get_height(), snake_);
        }
        
        // Check for collisions
        if (rules_.check_collision(snake_, map_)) {
            is_running_ = false;
            break;
        }
        
        // Update game state (this might include scoring, etc.)
        if (!rules_.update_game_state(snake_, food_, map_)) {
            is_running_ = false;
            break;
        }
        
        // Draw the map (placeholder for actual rendering)
        map_.draw();
        
        // Small delay to control game speed
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
    }
    
    // Game over logic
    std::cout << "Game Over!" << std::endl;
}