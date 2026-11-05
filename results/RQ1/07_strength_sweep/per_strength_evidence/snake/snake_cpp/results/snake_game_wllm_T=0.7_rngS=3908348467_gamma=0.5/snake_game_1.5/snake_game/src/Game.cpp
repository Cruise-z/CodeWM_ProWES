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
 * @brief Construct a new Game object.
 * 
 * Initializes all game components with default settings.
 */
Game::Game()
    : snake_({10, 10}),
      food_({15, 15}),
      map_(20, 20),
      rules_(),
      game_over_(false) {}

/**
 * @brief Run the main game loop.
 * 
 * This method orchestrates the game execution, including:
 * - Updating snake position
 * - Checking for collisions
 * - Handling food consumption
 * - Updating game state
 * - Drawing the game state
 * 
 * The loop continues until a game over condition is met.
 */
void Game::Run() {
    while (!game_over_) {
        // Move the snake
        snake_.Move();
        
        // Check for collisions
        game_over_ = rules_.CheckCollision(snake_, map_);
        
        // Check if food is consumed
        if (rules_.CheckFoodConsumption(snake_, food_)) {
            // Grow the snake
            snake_.Grow();
            
            // Generate new food
            food_.Generate({5, 5});  // Simple placeholder for new food position
        }
        
        // Update game state
        rules_.UpdateGameState(snake_, food_, map_, game_over_);
        
        // Draw the game state (in a real implementation, this would render to screen)
        // For now, we'll just print some debug info
        std::cout << "Snake position: [" << snake_.GetPosition()[0] << ", " 
                  << snake_.GetPosition()[1] << "]\n";
        std::cout << "Food position: [" << food_.GetPosition()[0] << ", " 
                  << food_.GetPosition()[1] << "]\n";
        std::cout << "Game over: " << (game_over_ ? "true" : "false") << "\n\n";
        
        // Simple delay to make the output readable (in a real game, this would be replaced with proper timing)
        // For testing purposes, we'll break after a few iterations
        static int iteration = 0;
        if (++iteration >= 5) {
            game_over_ = true;
        }
    }
}