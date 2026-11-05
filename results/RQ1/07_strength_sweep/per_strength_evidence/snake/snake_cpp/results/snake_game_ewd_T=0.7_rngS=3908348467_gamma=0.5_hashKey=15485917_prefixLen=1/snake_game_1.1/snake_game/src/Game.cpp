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
 * @brief Constructs a new Game instance with default dimensions.
 * 
 * Initializes the game with a standard 20x20 game map.
 */
Game::Game() : Game(20, 20) {}

/**
 * @brief Constructs a new Game instance with custom dimensions.
 * 
 * @param width The width of the game map
 * @param height The height of the game map
 */
Game::Game(int width, int height)
    : map_(width, height), snake_(), food_(), rules_() {}

/**
 * @brief Runs the main game loop.
 * 
 * This method orchestrates the game flow by repeatedly calling
 * update and render methods until the game ends.
 */
void Game::run() {
    // Initialize game state
    food_.generate({map_.get_width() / 2, map_.get_height() / 2});
    
    // Main game loop
    while (rules_.update_game_state(snake_, food_, map_)) {
        // In a real implementation, we would:
        // 1. Handle input
        // 2. Update game state
        // 3. Render the game
        // 4. Control frame rate
        
        // For now, just simulate a simple game loop
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
        
        // Move the snake
        snake_.move();
        
        // Check for food consumption
        if (rules_.check_food_consumption(snake_, food_)) {
            // Grow the snake
            snake_.grow();
            
            // Generate new food at random position
            // In a real implementation, we'd want to ensure the new position
            // doesn't collide with the snake's body
            Position new_food_pos{
                rand() % map_.get_width(),
                rand() % map_.get_height()
            };
            food_.generate(new_food_pos);
        }
        
        // Check for collisions
        if (rules_.check_collision(snake_, map_)) {
            // Game over logic would go here
            break;
        }
    }
    
    // Game over
    std::cout << "Game Over!" << std::endl;
}