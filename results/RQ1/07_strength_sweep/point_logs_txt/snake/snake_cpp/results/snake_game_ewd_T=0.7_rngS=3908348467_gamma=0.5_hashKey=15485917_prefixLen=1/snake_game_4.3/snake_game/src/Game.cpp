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
#include <thread>
#include <chrono>

/**
 * @brief Constructs a new Game instance with default components.
 * 
 * Initializes the game with a default map size, snake starting position,
 * and food placement.
 */
Game::Game() : snake_(std::make_pair(10, 10)), 
               food_(std::make_pair(5, 5)), 
               map_(20, 20),
               rules_() {
    // Initialize with default values
}

/**
 * @brief Runs the main game loop until the game ends.
 * 
 * This method orchestrates the game flow by updating the snake's position,
 * checking for collisions and food consumption, generating new food when
 * needed, and drawing the updated game state.
 */
void Game::run() {
    // Initial draw
    map_.draw();
    std::cout << "Welcome to Snake Game!" << std::endl;
    std::cout << "Use WASD keys to control the snake." << std::endl;
    std::cout << "Press 'q' to quit." << std::endl;
    
    // Game loop
    while (true) {
        // Move the snake
        snake_.move();
        
        // Check for collisions
        if (rules_.check_collision(snake_, map_)) {
            std::cout << "Game Over! Snake collided." << std::endl;
            break;
        }
        
        // Check if food is consumed
        if (rules_.check_food_consumption(snake_, food_)) {
            // Grow the snake
            snake_.grow();
            
            // Generate new food
            food_.generate(map_);
        }
        
        // Update game state
        rules_.update_game_state(snake_, food_, map_);
        
        // Draw the updated game state
        map_.draw();
        
        // Small delay to control game speed
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
    }
}