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
 * Initializes all game components with default settings.
 * The game map is set to a standard size of 20x20 cells.
 */
Game::Game()
    : snake_(Position{10, 10}, 1),
      food_(Position{15, 15}),
      map_(20, 20),
      rules_() {}

/**
 * @brief Runs the main game loop.
 * 
 * This method orchestrates the game execution, including:
 * - Updating snake position
 * - Checking for collisions
 * - Handling food consumption
 * - Managing game state transitions
 * 
 * The loop continues until a game-over condition is met.
 */
void Game::Run() {
    std::cout << "Starting Snake Game...\n";
    
    // Main game loop
    while (true) {
        // Move the snake
        snake_.Move(Direction::RIGHT);  // Default movement, would be controlled by input in a full implementation
        
        // Check for collisions
        if (rules_.CheckCollision(snake_, map_)) {
            std::cout << "Game Over! Snake collided with boundary or itself.\n";
            break;
        }
        
        // Check if food is consumed
        if (rules_.CheckFoodConsumption(snake_, food_)) {
            // Grow the snake
            snake_.Grow();
            
            // Generate new food
            food_.Generate(snake_, map_);
        }
        
        // Update game state
        if (!rules_.UpdateGameState(snake_, food_, map_)) {
            std::cout << "Game Over!\n";
            break;
        }
        
        // Draw the game state (simplified for this example)
        std::cout << "Snake position: (" << snake_.GetPosition().x << ", " << snake_.GetPosition().y << ")\n";
        std::cout << "Food position: (" << food_.GetPosition().x << ", " << food_.GetPosition().y << ")\n";
        std::cout << "---\n";
        
        // Brief pause to see the game progression
        // In a real implementation, this would be replaced with proper timing
        break;  // For demo purposes, just run once
    }
}