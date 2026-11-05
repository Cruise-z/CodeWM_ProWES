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
 * Initializes all game components including the snake, food, map, and rules.
 */
Game::Game()
    : snake_(),
      food_(),
      map_(),
      rules_(),
      game_over_(false) {
}

/**
 * @brief Runs the main game loop.
 * 
 * This method orchestrates the game execution, calling appropriate methods
 * on game components to update state and handle events.
 */
void Game::run() {
    // Initialize game components
    food_.generate(map_.getWidth(), map_.getHeight());
    
    // Main game loop
    while (!game_over_) {
        // Clear screen (platform-specific)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the game state
        map_.draw();
        snake_.move();
        
        // Check for collisions and food consumption
        game_over_ = !rules_.updateGameState(snake_, food_, map_, game_over_);
        
        // Small delay to control game speed
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
    }
    
    std::cout << "Game Over!" << std::endl;
}