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
Game::Game() {}

/**
 * @brief Runs the main game loop.
 * 
 * This method contains the primary game execution logic, including
 * processing user input, updating game state, and rendering the game.
 * The loop continues until the game ends.
 */
void Game::run() {
    // Main game loop
    while (true) {
        // Process user input (placeholder for actual input handling)
        // In a real implementation, this would read keyboard input
        
        // Move the snake
        snake_.move();
        
        // Check for collisions
        if (rules_.checkCollision(snake_, map_)) {
            std::cout << "Game Over! Snake collided." << std::endl;
            break;
        }
        
        // Check for food consumption
        if (rules_.checkFoodConsumption(snake_, food_)) {
            // Grow the snake
            snake_.grow();
            
            // Generate new food
            food_.generate();
        }
        
        // Update game state
        if (!rules_.updateGameState(snake_, food_, map_)) {
            std::cout << "Game Over!" << std::endl;
            break;
        }
        
        // Draw the game state
        map_.draw();
        
        // Small delay to control game speed
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
    }
}