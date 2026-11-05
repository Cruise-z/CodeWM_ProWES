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
 * Initializes all game components including the snake, food, map, and rules.
 * Sets up the initial game state.
 */
Game::Game() : snake_(std::pair<int, int>(10, 10)), 
               food_(std::pair<int, int>(5, 5)), 
               map_(20, 20),
               rules_() {
    // Initialize the game components with default values
    // Snake starts at center of the map
    // Food starts at a fixed position
    // Map is 20x20 cells
}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the game loop which handles user input, updates game state,
 * checks for collisions, and renders the game screen.
 * This method continues running until the game ends.
 */
void Game::run() {
    // Generate initial food
    food_.generate(map_);
    
    // Main game loop
    while (true) {
        // Clear screen (platform-specific)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the game map
        map_.draw();
        
        // Draw the snake
        // Note: Drawing logic would typically be in the Map class
        // but for simplicity, we'll just show the snake's head position here
        
        // Draw the food
        // Note: Drawing logic would typically be in the Map class
        
        // Check for collisions
        if (rules_.check_collision(snake_, map_)) {
            std::cout << "Game Over! Snake collided with itself or the wall." << std::endl;
            break;
        }
        
        // Check if food was consumed
        if (rules_.check_food_consumption(snake_, food_)) {
            // Consume the food
            food_.consume();
            
            // Grow the snake
            snake_.grow();
            
            // Generate new food
            food_.generate(map_);
        }
        
        // Move the snake (for demo purposes, we'll move it right)
        // In a real game, this would come from user input
        snake_.move(Direction::RIGHT);
        
        // Small delay to control game speed
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
    }
}