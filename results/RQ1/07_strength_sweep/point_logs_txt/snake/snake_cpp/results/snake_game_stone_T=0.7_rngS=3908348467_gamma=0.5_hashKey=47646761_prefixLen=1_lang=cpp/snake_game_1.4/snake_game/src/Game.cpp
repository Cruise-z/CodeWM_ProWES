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
 */
Game::Game()
    : snake_(Position(10, 10)),
      food_(map_),
      rules_(map_, snake_, food_),
      game_over_(false) {}

/**
 * @brief Runs the main game loop.
 * 
 * This method orchestrates the game flow, including updating game state,
 * handling input, rendering, and checking for game over conditions.
 */
void Game::run() {
    while (!game_over_) {
        // Clear screen (platform-specific)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif

        // Draw the current state of the game
        map_.draw();
        
        // Update game state
        rules_.updateGameState();
        
        // Check for game over conditions
        if (rules_.checkCollision()) {
            game_over_ = true;
            break;
        }
        
        // Small delay to control game speed
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
    }
    
    // Display game over message
    std::cout << "Game Over!" << std::endl;
}