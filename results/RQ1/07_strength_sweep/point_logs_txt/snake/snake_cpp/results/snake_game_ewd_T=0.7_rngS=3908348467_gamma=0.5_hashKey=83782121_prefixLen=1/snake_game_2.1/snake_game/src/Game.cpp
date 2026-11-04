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
 * Initializes all game components including the snake, food,
 * map, and rules.
 */
Game::Game() {}

/**
 * @brief Runs the main game loop.
 * 
 * This method controls the flow of the game, including updating
 * game state, checking for collisions, and handling user input.
 * The game continues until a game-over condition is met.
 */
void Game::run() {
    // Game loop
    while (rules_.update_game_state(snake_, food_, map_)) {
        // Draw the current state of the game
        map_.draw();
        
        // Move the snake
        snake_.move();
        
        // Generate new food if needed
        if (!food_.is_available()) {
            food_.generate(map_);
        }
        
        // Small delay to control game speed
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
    }
    
    // Game over - draw final state
    map_.draw();
    std::cout << "Game Over!" << std::endl;
}