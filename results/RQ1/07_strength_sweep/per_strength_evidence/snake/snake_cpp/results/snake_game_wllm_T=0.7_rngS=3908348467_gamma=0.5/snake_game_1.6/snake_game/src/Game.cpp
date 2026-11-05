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
 * @brief Constructs a new Game instance with default settings.
 * 
 * Initializes the game with a standard map size and creates
 * instances of all required game components.
 */
Game::Game()
    : snake_({10, 10}),
      food_({15, 15}),
      map_(20, 20),
      rules_(),
      is_game_over_(false) {
}

/**
 * @brief Runs the main game loop.
 * 
 * This method orchestrates the game execution, handling the sequence
 * of operations including snake movement, food generation, collision
 * detection, and game state updates until the game ends.
 */
void Game::Run() {
    while (!is_game_over_) {
        // Move the snake
        snake_.Move();
        
        // Check for collisions
        if (rules_.CheckCollision(snake_, map_)) {
            is_game_over_ = true;
            break;
        }
        
        // Check for food consumption
        if (rules_.CheckFoodConsumption(snake_, food_)) {
            // Grow the snake
            snake_.Grow();
            
            // Generate new food
            // In a real implementation, this would be at a random position
            // For simplicity, we'll just place it at a fixed position
            food_.Generate({5, 5});
        }
        
        // Update game state
        rules_.UpdateGameState(snake_, food_, is_game_over_);
        
        // In a real game, we would have a delay here to control speed
        // and possibly render the game state
    }
    
    std::cout << "Game Over!" << std::endl;
}