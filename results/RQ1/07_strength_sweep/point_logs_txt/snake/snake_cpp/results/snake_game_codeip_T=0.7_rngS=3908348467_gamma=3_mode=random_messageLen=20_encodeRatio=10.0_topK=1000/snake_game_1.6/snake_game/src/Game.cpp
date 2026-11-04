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
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"
#include <iostream>

/**
 * @brief Construct a new Game object.
 * 
 * Initializes all game components including snake, food, map, and rules.
 */
Game::Game()
    : snake_(Snake()),
      food_(Food()),
      map_(Map(10, 10)),  // Default map size
      rules_(Rules()) {}

/**
 * @brief Run the main game loop.
 * 
 * Executes the game loop which handles input, updates game state,
 * checks collisions, and renders the game.
 */
void Game::run() {
    // Initialize game components
    snake_.setPosition(5, 5);  // Start snake in the middle
    food_.generate(7, 7);      // Generate initial food
    
    std::cout << "Starting Snake Game...\n";
    
    // Main game loop
    while (true) {
        // In a real implementation, we would:
        // 1. Handle input
        // 2. Update snake position
        // 3. Check for collisions
        // 4. Check for food consumption
        // 5. Update game state
        // 6. Render the game
        
        // For now, just demonstrate the basic flow
        std::cout << "Game running...\n";
        
        // Simple demonstration of rules application
        if (rules_.updateGameState(snake_, food_, map_)) {
            // Game continues
            break;
        }
        
        // Break after one iteration for demo purposes
        break;
    }
    
    std::cout << "Game Over!\n";
}