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
Game::Game() : snake_(Point(10, 10)), food_(), map_(), rules_(map_) {
    // Initialize the game components
    food_.generate(Point(15, 15));
}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the game loop which handles user input, updates game state,
 * checks collisions, and renders the game.
 */
void Game::run() {
    bool game_over = false;
    
    while (!game_over) {
        // Clear screen (platform-specific)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the game elements
        map_.draw();
        snake_.move(Direction::RIGHT);  // Example movement, in a real game this would be input-based
        food_.generate(Point(15, 15));  // Example food generation, in a real game this would be conditional
        
        // Check for collisions
        if (rules_.checkCollision(snake_)) {
            game_over = true;
            break;
        }
        
        // Check for food consumption
        if (rules_.checkFoodConsumption(snake_, food_)) {
            snake_.grow();
            food_.consume();
            // Generate new food at a random position
            // In a real implementation, we'd generate at a random valid position
            food_.generate(Point(5, 5));
        }
        
        // Update game state
        rules_.updateGameState(snake_, food_, game_over);
        
        // Small delay to control game speed
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
    }
    
    std::cout << "Game Over!" << std::endl;
}