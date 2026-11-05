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
    : snake_({10, 10}),  // Start snake at center
      food_(20, 20),     // Initialize food with map dimensions
      map_(20, 20),       // Initialize map with dimensions
      rules_(snake_, food_, map_),  // Initialize rules with references
      game_over_(false) {
}

/**
 * @brief Runs the main game loop.
 * 
 * This method contains the primary game loop that continues until the game
 * ends. It handles user input, updates game state, and renders the game.
 * 
 * @return bool True if the game exited normally, false otherwise.
 */
bool Game::run() {
    // In a real implementation, this would contain the main game loop
    // with input handling, rendering, and state updates
    
    // For now, we'll just simulate a simple run
    try {
        // Simulate some game steps
        snake_.move();
        rules_.check_collision();
        rules_.check_food_consumption();
        
        // Draw the map (this is just a placeholder for actual rendering)
        map_.draw();
        
        // In a full implementation, this would be more complex
        // and handle user input, timing, etc.
        return true;
    } catch (const std::exception& e) {
        std::cerr << "Error during game run: " << e.what() << std::endl;
        return false;
    }
}