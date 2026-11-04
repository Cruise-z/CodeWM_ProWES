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

/**
 * @brief Constructs a new Game instance.
 * 
 * Initializes all game components including the snake, food, map, and rules.
 */
Game::Game() : snake_(), food_(), map_(), rules_() {}

/**
 * @brief Runs the main game loop.
 * 
 * This method contains the primary game execution logic, including:
 * - Handling user input (in a real implementation)
 * - Updating game state
 * - Rendering the game
 * - Checking game conditions
 * 
 * The method continues running until the game ends.
 */
void Game::run() {
    bool game_over = false;
    
    // Initial setup
    food_.generate();
    
    while (!game_over) {
        // Clear screen (platform dependent)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the game state
        map_.draw();
        snake_.move();
        
        // Check for collisions
        if (rules_.check_collision(snake_, map_)) {
            game_over = true;
            break;
        }
        
        // Check for food consumption
        if (rules_.check_food_consumption(snake_, food_)) {
            snake_.grow();
            food_.consume();
            food_.generate();
        }
        
        // Update game state
        rules_.update_game_state(snake_, food_, map_, game_over);
        
        // Brief pause to control game speed
        // In a real implementation, this would use proper timing
        #ifdef _WIN32
            Sleep(100);  // Windows sleep in milliseconds
        #else
            usleep(100000);  // Linux sleep in microseconds
        #endif
    }
    
    // Game over screen
    std::cout << "Game Over! Final score: " << snake_.get_length() << std::endl;
}