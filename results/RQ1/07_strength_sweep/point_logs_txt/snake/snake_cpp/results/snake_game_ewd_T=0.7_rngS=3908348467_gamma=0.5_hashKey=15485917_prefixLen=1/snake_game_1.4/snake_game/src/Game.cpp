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
 * Sets up the game map, snake, food, and rules.
 */
Game::Game()
    : snake_(),
      food_(),
      map_(),
      rules_(map_) {
}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the game loop which handles:
 * - Snake movement
 * - Food generation and consumption
 * - Collision detection
 * - Game state updates
 * 
 * This method continues running until the game ends.
 */
void Game::run() {
    bool game_over = false;
    
    // Initial food generation
    food_.generate(map_);
    
    while (!game_over) {
        // Draw the current state of the map
        map_.draw();
        
        // Move the snake
        snake_.move();
        
        // Check for collisions
        if (rules_.checkCollision(snake_)) {
            game_over = true;
            break;
        }
        
        // Check for food consumption
        if (rules_.checkFoodConsumption(snake_, food_)) {
            // Grow the snake
            snake_.grow();
            
            // Generate new food
            food_.generate(map_);
        }
        
        // Update game state
        rules_.updateGameState(snake_, food_, game_over);
        
        // Small delay to control game speed
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
    }
    
    std::cout << "Game Over!" << std::endl;
}