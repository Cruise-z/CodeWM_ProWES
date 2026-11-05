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
 * Sets the initial game state to not game over.
 */
Game::Game()
    : snake_(),
      food_(),
      map_(),
      rules_(),
      is_game_over_(false) {
}

/**
 * @brief Runs the main game loop.
 * 
 * This method orchestrates the game execution by:
 * 1. Updating the snake's position
 * 2. Checking for collisions
 * 3. Checking for food consumption
 * 4. Generating new food if needed
 * 5. Drawing the updated game state
 * 6. Updating game state based on rules
 * 
 * The loop continues until a game over condition is met.
 */
void Game::Run() {
    // Initialize the game by generating initial food
    food_.Generate();
    
    // Main game loop
    while (!is_game_over_) {
        // Update the snake's position
        snake_.Move();
        
        // Check for collisions
        if (rules_.CheckCollision()) {
            is_game_over_ = true;
            break;
        }
        
        // Check for food consumption
        if (rules_.CheckFoodConsumption()) {
            // Grow the snake when food is consumed
            snake_.Grow();
            
            // Generate new food
            food_.Generate();
        }
        
        // Draw the current game state
        map_.Draw();
        
        // Update game state based on rules
        rules_.UpdateGameState();
    }
    
    // Game over logic can be added here if needed
    std::cout << "Game Over!" << std::endl;
}