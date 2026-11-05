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
#include <chrono>
#include <thread>

/**
 * @brief Constructs a new Game instance.
 * 
 * Initializes the game components with default settings.
 */
Game::Game()
    : snake_(Position{10, 10}, 1),
      food_(Position{15, 15}),
      map_(20, 20),
      rules_() {}

/**
 * @brief Runs the main game loop.
 * 
 * This method orchestrates the game flow by updating game state,
 * handling user input, rendering the game, and checking for game over conditions.
 */
void Game::Run() {
    // Initialize game state
    bool game_over = false;
    
    // Main game loop
    while (!game_over) {
        // In a real implementation, this would handle user input
        // For now, we'll just move the snake forward
        
        // Move the snake
        snake_.Move(Direction::RIGHT);
        
        // Update game state (check for collisions, food consumption, etc.)
        game_over = !rules_.UpdateGameState(snake_, food_, map_);
        
        // Draw the game state (in a real implementation, this would render to screen)
        // For now, we'll just print a simple representation
        std::cout << "Snake position: (" << snake_.GetPosition().x << ", " 
                  << snake_.GetPosition().y << ")\n";
        std::cout << "Food position: (" << food_.GetPosition().x << ", " 
                  << food_.GetPosition().y << ")\n";
        std::cout << "Game over: " << (game_over ? "Yes" : "No") << "\n";
        std::cout << "------------------------\n";
        
        // Small delay to make the output visible
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
    }
    
    std::cout << "Game Over! Final snake length: " << snake_.GetLength() << std::endl;
}