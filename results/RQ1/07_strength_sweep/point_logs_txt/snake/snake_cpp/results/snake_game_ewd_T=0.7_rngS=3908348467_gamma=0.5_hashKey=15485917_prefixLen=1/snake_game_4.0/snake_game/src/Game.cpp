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
 * Initializes all game components with default values.
 */
Game::Game() : snake_(Point(5, 5)), 
               food_(10, 10, snake_), 
               map_(10, 10),
               rules_() {}

/**
 * @brief Runs the main game loop.
 * 
 * This method orchestrates the game execution, including updating game
 * state, checking collisions, and handling user input.
 */
void Game::run() {
    // Initialize the game by drawing the map
    map_.draw();
    
    // Simple game loop - in a real implementation, this would handle
    // user input and timing properly
    while (true) {
        // Move the snake
        snake_.move(Direction::RIGHT);
        
        // Check for collisions or food consumption
        bool game_over = !rules_.updateGameState(snake_, food_, map_);
        
        // Draw the updated game state
        map_.draw();
        
        // Display current snake position
        auto position = snake_.getPosition();
        std::cout << "Snake position: (" << position.x << ", " << position.y << ")\n";
        
        // Check if game should end
        if (game_over) {
            std::cout << "Game Over!\n";
            break;
        }
        
        // Small delay to control game speed
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
    }
}