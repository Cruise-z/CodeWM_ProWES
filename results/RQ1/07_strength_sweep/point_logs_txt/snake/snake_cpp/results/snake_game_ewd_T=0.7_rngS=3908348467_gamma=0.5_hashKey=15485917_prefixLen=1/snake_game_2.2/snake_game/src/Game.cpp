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
    : snake_(Point{10, 10}),  // Start snake at center
      food_(),
      map_(),
      rules_() {
}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the primary game loop which handles user input, updates game
 * state, renders the game, and checks for game over conditions.
 * This method will continue running until the game ends.
 */
void Game::Run() {
    // In a full implementation, this would contain the main game loop
    // with input handling, state updates, and rendering
    
    // For now, we'll just demonstrate the basic flow
    std::cout << "Starting game..." << std::endl;
    
    // Generate initial food
    food_.Generate(map_);
    
    // Simple game loop simulation
    bool game_running = true;
    while (game_running) {
        // In a real game, we would:
        // 1. Handle user input
        // 2. Update snake position
        // 3. Check for collisions and food consumption
        // 4. Update game state
        // 5. Render the game
        // 6. Check if game should continue
        
        // For this minimal implementation, we'll just simulate a few steps
        snake_.Move();
        
        // Check if snake ate food
        if (rules_.CheckFoodConsumption(snake_, food_)) {
            snake_.Grow();
            food_.Consume();
            // Generate new food
            food_.Generate(map_);
        }
        
        // Check for collisions
        if (rules_.CheckCollision(snake_, map_)) {
            std::cout << "Game Over!" << std::endl;
            game_running = false;
        }
        
        // In a real game, we'd render here
        map_.Draw();
        
        // Break after a few iterations for demo purposes
        static int iterations = 0;
        if (++iterations > 5) {
            game_running = false;
        }
    }
    
    std::cout << "Game ended." << std::endl;
}