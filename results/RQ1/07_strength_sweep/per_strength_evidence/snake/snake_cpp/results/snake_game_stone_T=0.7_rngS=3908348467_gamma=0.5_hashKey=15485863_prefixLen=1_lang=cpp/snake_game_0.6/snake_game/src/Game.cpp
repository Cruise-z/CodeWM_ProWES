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
 * @brief Constructs a new Game object.
 * 
 * Initializes all game components including snake, food, map, and rules.
 */
Game::Game()
    : snake_({10, 10}),  // Initialize snake at position (10, 10)
      food_(),
      map_(20, 20),       // Initialize map with width 20 and height 20
      rules_(map_),
      is_running_(false) {
}

/**
 * @brief Runs the main game loop.
 * 
 * This method executes the primary game loop which handles input,
 * updates game state, and renders the game.
 */
void Game::run() {
    is_running_ = true;
    
    // Generate initial food
    food_.generate(map_.get_width(), map_.get_height());
    
    std::cout << "Starting Snake Game..." << std::endl;
    std::cout << "Use WASD keys to control the snake. Press Q to quit." << std::endl;
    
    while (is_running_) {
        // Clear screen (platform dependent)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the game elements
        map_.draw();
        snake_.move();
        
        // Check for collisions
        if (rules_.check_collision(snake_)) {
            std::cout << "Game Over! Snake collided with itself or the boundary." << std::endl;
            is_running_ = false;
            break;
        }
        
        // Check for food consumption
        if (rules_.check_food_consumption(snake_, food_)) {
            snake_.grow();
            food_.consume();
            // Generate new food after consumption
            food_.generate(map_.get_width(), map_.get_height());
        }
        
        // Update game state
        std::int32_t score = 0;  // In a real implementation, this would be tracked
        if (!rules_.update_game_state(snake_, food_, score)) {
            is_running_ = false;
            break;
        }
        
        // Display current state
        std::cout << "Score: " << score << std::endl;
        std::cout << "Snake Length: " << snake_.get_length() << std::endl;
        
        // Small delay to control game speed
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
    }
}