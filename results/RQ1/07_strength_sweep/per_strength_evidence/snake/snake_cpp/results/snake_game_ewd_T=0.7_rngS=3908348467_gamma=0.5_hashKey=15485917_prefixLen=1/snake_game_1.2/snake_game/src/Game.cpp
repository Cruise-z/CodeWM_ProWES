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
      map_(20, 20),
      rules_() {
}

/**
 * @brief Runs the main game loop.
 * 
 * This method orchestrates the game execution by calling the necessary
 * methods on game components in the correct order.
 */
void Game::Run() {
    // Generate initial food
    food_.Generate(10, 10);
    
    // Main game loop
    while (true) {
        // Move the snake
        snake_.Move(Direction::RIGHT);  // Default movement, would be controlled by input in a real game
        
        // Check for collisions
        if (rules_.CheckCollision(snake_, map_)) {
            std::cout << "Game Over! Snake collided with wall or itself." << std::endl;
            break;
        }
        
        // Check for food consumption
        if (rules_.CheckFoodConsumption(snake_, food_)) {
            // Grow the snake
            snake_.Grow();
            
            // Generate new food
            food_.Generate(5, 5);  // Simple random generation for demo
        }
        
        // Update game state
        if (!rules_.UpdateGameState(snake_, food_, map_)) {
            std::cout << "Game Ended." << std::endl;
            break;
        }
        
        // In a real game, this would be replaced with actual rendering logic
        // For now, we just print some debug info
        std::cout << "Snake position: ";
        for (const auto& pos : snake_.GetPosition()) {
            std::cout << "(" << pos.first << "," << pos.second << ") ";
        }
        std::cout << std::endl;
        
        // Break after a few iterations for demo purposes
        static int iteration = 0;
        if (++iteration > 10) {
            break;
        }
    }
}