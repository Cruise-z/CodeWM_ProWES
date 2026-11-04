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
    : snake_(),
      food_(),
      map_(),
      rules_(),
      game_over_(false) {
}

/**
 * @brief Runs the main game loop.
 * 
 * This method contains the primary game loop that handles input, updates
 * game state, and renders the game. It continues running until the game ends.
 */
void Game::Run() {
    // Initialize the game state
    food_.Generate();
    
    // Main game loop
    while (!game_over_) {
        // Clear screen (platform-specific implementation would go here)
        // For now, we'll just print a simple message
        
        // Draw the game elements
        map_.Draw();
        snake_.Move();
        food_.Generate();  // In a real implementation, this might be conditional
        
        // Check for collisions
        if (rules_.CheckCollision(snake_, map_)) {
            game_over_ = true;
            break;
        }
        
        // Check for food consumption
        if (rules_.CheckFoodConsumption(snake_, food_)) {
            snake_.Grow();
            food_.Consume();
            food_.Generate();  // Generate new food after consumption
        }
        
        // Update game state
        rules_.UpdateGameState(snake_, food_, map_, game_over_);
        
        // Small delay to control game speed (platform-specific)
        // usleep(500000); // 0.5 seconds delay
        
        // For demo purposes, let's break after a few iterations
        // In a real game, this would be replaced with proper input handling
        static int iteration = 0;
        if (++iteration > 10) {
            game_over_ = true;
        }
    }
    
    // Game over message
    std::cout << "Game Over!" << std::endl;
}