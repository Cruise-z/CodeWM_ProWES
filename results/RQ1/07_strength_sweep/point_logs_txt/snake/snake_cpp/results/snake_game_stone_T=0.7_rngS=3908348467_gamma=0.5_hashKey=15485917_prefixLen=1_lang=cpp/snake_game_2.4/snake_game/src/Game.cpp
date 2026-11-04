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
    : snake_(std::vector<std::int32_t>{5, 5}),
      food_(std::vector<std::int32_t>{3, 3}),
      map_(10, 10),
      rules_(),
      is_running_(true) {}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the primary game loop which handles user input, updates game
 * state, checks for collisions, and renders the game screen until the
 * game ends.
 */
void Game::run() {
    // In a real implementation, this would handle user input and game timing
    // For this simplified version, we'll just demonstrate the flow
    
    // Initialize game state
    food_.generate(map_.get_width(), map_.get_height());
    
    // Simple game loop simulation
    while (is_running_) {
        // Clear screen (platform-specific)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the game map
        map_.draw();
        
        // Draw the snake and food (simplified)
        std::cout << "Snake position: (" << snake_.get_position()[0] 
                  << ", " << snake_.get_position()[1] << ")" << std::endl;
        std::cout << "Food position: (" << food_.get_position()[0] 
                  << ", " << food_.get_position()[1] << ")" << std::endl;
        
        // Check for food consumption
        if (rules_.check_food_consumption(snake_, food_)) {
            snake_.grow();
            food_.consume();
            food_.generate(map_.get_width(), map_.get_height());
        }
        
        // Move the snake (simple hardcoded movement for demo)
        snake_.move(Direction::UP);
        
        // Check for collisions
        if (rules_.check_collision(snake_, map_)) {
            is_running_ = false;
        }
        
        // Update game state
        is_running_ = rules_.update_game_state(snake_, food_, map_);
        
        // Small delay to make the game visible
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
        
        // Break after a few iterations for demonstration
        static int count = 0;
        if (++count > 10) {
            break;
        }
    }
    
    std::cout << "Game Over!" << std::endl;
}