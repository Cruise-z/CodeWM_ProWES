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
Game::Game()
    : snake_(Point(10, 10)),  // Start snake in the middle of the map
      food_(map_),
      map_(20, 20),            // Default map size
      rules_(),
      is_running_(true) {
}

/**
 * @brief Runs the main game loop.
 * 
 * This method orchestrates the game flow by updating the snake position,
 * checking for collisions, handling food consumption, and drawing the game
 * state. The loop continues until the game ends.
 */
void Game::Run() {
    while (is_running_) {
        // Clear screen (platform-specific)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the current game state
        map_.Draw(snake_, food_);
        
        // Update game state
        is_running_ = rules_.UpdateGameState(snake_, food_, map_);
        
        // Simple delay for visualization (platform-specific)
        #ifdef _WIN32
            Sleep(500);  // Windows sleep in milliseconds
        #else
            usleep(500000);  // Linux sleep in microseconds
        #endif
    }
}