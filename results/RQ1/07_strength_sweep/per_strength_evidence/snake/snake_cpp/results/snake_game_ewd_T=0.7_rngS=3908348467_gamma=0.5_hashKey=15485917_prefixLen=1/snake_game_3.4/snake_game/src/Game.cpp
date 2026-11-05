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
Game::Game()
    : snake_(Position(10, 10)),
      food_(Position(15, 15)),
      map_(20, 20),
      rules_() {
}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the primary game loop which handles user input, updates game
 * state, and renders the game. This method continues running until the
 * game ends.
 */
void Game::run() {
    // Initialize game state
    bool game_over = false;
    
    // Main game loop
    while (!game_over) {
        // Clear screen (platform-specific)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the game elements
        map_.draw();
        snake_.draw();  // Note: This would need to be implemented in Snake class
        food_.draw();   // Note: This would need to be implemented in Food class
        
        // Handle user input (simplified - in reality this would be more complex)
        // For this example, we'll just move the snake forward
        snake_.move(Direction::RIGHT);
        
        // Check for collisions
        if (Rules::checkCollision(snake_, map_)) {
            game_over = true;
            break;
        }
        
        // Check for food consumption
        bool food_consumed = Rules::checkFoodConsumption(snake_, food_);
        Rules::updateGameState(snake_, food_, map_, food_consumed);
        
        // Small delay to control game speed
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
    }
    
    // Display game over message
    std::cout << "Game Over!" << std::endl;
}