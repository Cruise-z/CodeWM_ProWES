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
 * Initializes the game components with default settings.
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
    // Simple game loop with fixed delay for demonstration
    while (!game_over_) {
        // In a real implementation, this would handle input, update state,
        // render the game, and check for game over conditions
        
        // For now, we'll just simulate a simple update cycle
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
        
        // Update game state
        game_over_ = !rules_.updateGameState();
        
        // Draw the map (in a real implementation, this would render to screen)
        map_.draw();
        
        // In a real implementation, we would also handle input here
        // For example, reading keyboard input to change snake direction
        
        // For testing purposes, we'll break after a few iterations
        static int iteration = 0;
        if (++iteration > 5) {
            game_over_ = true;
        }
    }
    
    std::cout << "Game Over!" << std::endl;
}