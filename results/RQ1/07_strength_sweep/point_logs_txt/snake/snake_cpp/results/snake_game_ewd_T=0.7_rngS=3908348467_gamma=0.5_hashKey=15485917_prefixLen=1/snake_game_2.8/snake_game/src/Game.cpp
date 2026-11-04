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
 * @brief Constructs a new Game instance.
 * 
 * Initializes all game components including snake, food, map, and rules.
 */
Game::Game() {}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the game loop which handles user input, updates game state,
 * checks collisions, and renders the game.
 */
void Game::run() {
    // Initialize the game components
    snake_ = Snake({10, 10});  // Start snake at center
    food_.generate({5, 5});    // Place initial food
    map_ = Map(20, 20);        // Create 20x20 map
    
    // Main game loop
    while (true) {
        // Clear screen (platform-specific)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the game elements
        map_.draw();
        snake_.move(Direction::RIGHT);  // Example movement
        
        // Check for food consumption
        bool food_consumed = rules_.checkFoodConsumption(snake_, food_);
        
        // Check for collisions
        bool collision_occurred = rules_.checkCollision(snake_, map_);
        
        // Update game state
        rules_.updateGameState(snake_, food_, map_, food_consumed, collision_occurred);
        
        // Check if game should continue
        if (collision_occurred) {
            break;  // End game on collision
        }
        
        // Small delay to control game speed
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
    }
    
    // Display game over message
    std::cout << "Game Over!" << std::endl;
}