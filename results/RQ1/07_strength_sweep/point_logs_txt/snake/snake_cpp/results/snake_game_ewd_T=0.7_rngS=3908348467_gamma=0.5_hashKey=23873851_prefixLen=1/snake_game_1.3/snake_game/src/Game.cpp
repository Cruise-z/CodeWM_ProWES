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
 * @brief Construct a new Game object.
 * 
 * Initializes all game components including snake, food, map, and rules.
 */
Game::Game() : snake_(), food_(), map_(), rules_() {}

/**
 * @brief Run the main game loop.
 * 
 * This method contains the primary game execution logic,
 * including updating game state, handling input, and rendering.
 * The loop continues until the game ends.
 */
void Game::run() {
    // Initial setup
    food_.generate(snake_, map_.get_width(), map_.get_height());
    
    // Game loop
    while (rules_.update_game_state(snake_, food_, map_)) {
        // Clear screen (platform dependent)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the game state
        map_.draw();
        snake_.move();
        
        // Small delay to control game speed
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
    }
    
    // Game over message
    std::cout << "Game Over!" << std::endl;
}