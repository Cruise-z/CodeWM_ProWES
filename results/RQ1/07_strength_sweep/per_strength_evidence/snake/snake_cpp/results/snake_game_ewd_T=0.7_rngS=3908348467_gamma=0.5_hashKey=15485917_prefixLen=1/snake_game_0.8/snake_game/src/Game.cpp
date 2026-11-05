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
 * Sets up the initial game state.
 */
Game::Game()
    : snake_(),
      food_(),
      map_(),
      rules_() {
}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the game loop which handles input, updates game state, and renders
 * the game display until the game ends.
 */
void Game::run() {
    // Generate initial food
    food_.generate();
    
    bool game_running = true;
    while (game_running) {
        // Clear screen (platform-specific)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw game elements
        map_.draw();
        snake_.move(Direction::RIGHT);  // Simplified for example - in real game this would be input-based
        
        // Check for collisions
        game_running = !rules_.checkCollision(snake_, map_);
        
        // Check for food consumption
        if (rules_.checkFoodConsumption(snake_, food_)) {
            snake_.grow();
            food_.consume();
            food_.generate();
        }
        
        // Update game state
        game_running = rules_.updateGameState(snake_, food_, map_);
        
        // Small delay to control game speed
        usleep(500000);  // 0.5 seconds
    }
}