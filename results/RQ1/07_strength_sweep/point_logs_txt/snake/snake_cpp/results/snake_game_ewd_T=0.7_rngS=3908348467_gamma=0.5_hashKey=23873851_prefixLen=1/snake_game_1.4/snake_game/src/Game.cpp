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
 */
Game::Game()
    : snake_(),
      food_(),
      map_(),
      rules_() {}

/**
 * @brief Runs the main game loop.
 * 
 * This method contains the primary game logic loop which handles:
 * - Snake movement
 * - Food generation
 * - Collision detection
 * - Food consumption checks
 * - Game state updates
 * 
 * The loop continues until the game ends.
 */
void Game::run() {
    std::cout << "Starting Snake Game...\n";
    
    // Initial food generation
    food_.generate();
    
    // Main game loop
    while (true) {
        // Draw the current game state
        map_.draw();
        snake_.move();
        
        // Check for collisions
        if (rules_.check_collision(snake_, map_)) {
            std::cout << "Game Over! Snake collided with itself or boundaries.\n";
            break;
        }
        
        // Check for food consumption
        if (rules_.check_food_consumption(snake_, food_)) {
            // Grow the snake
            snake_.grow();
            
            // Consume the food
            food_.consume();
            
            // Generate new food
            food_.generate();
        }
        
        // Update game state
        if (!rules_.update_game_state(snake_, food_, map_)) {
            std::cout << "Game Over!\n";
            break;
        }
        
        // Small delay to control game speed
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
    }
}