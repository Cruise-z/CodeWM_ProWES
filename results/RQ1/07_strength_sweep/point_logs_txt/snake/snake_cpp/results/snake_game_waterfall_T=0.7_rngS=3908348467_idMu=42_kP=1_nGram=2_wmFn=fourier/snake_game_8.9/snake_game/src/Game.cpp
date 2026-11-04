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
#include <thread>
#include <chrono>

/**
 * @brief Construct a new Game object.
 */
Game::Game() : snake_(), food_(), map_(), rules_() {}

/**
 * @brief Run the main game loop.
 *
 * This method initializes the game components and executes
 * the main game loop until the game ends.
 */
void Game::Run() {
    // Initial food generation
    food_.Generate(map_.GetWidth() - 1, map_.GetHeight() - 1);
    
    // Game loop
    while (!rules_.IsGameOver()) {
        // Clear screen (platform-specific)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the current game state
        map_.Draw();
        std::cout << "Score: " << snake_.GetPosition().size() - 1 << std::endl;
        
        // Simple input handling (for demonstration)
        // In a real implementation, this would be replaced with actual input handling
        std::cout << "Use WASD to move (or Q to quit): ";
        char input;
        std::cin >> input;
        
        if (input == 'q' || input == 'Q') {
            break;
        }
        
        // Process input
        switch (input) {
            case 'w':
            case 'W':
                snake_.Move('U');
                break;
            case 's':
            case 'S':
                snake_.Move('D');
                break;
            case 'a':
            case 'A':
                snake_.Move('L');
                break;
            case 'd':
            case 'D':
                snake_.Move('R');
                break;
            default:
                // Invalid input, do nothing
                break;
        }
        
        // Check for food consumption
        if (rules_.CheckFoodConsumption(snake_, food_)) {
            snake_.Grow();
            food_.Consume();
            food_.Generate(map_.GetWidth() - 1, map_.GetHeight() - 1);
        }
        
        // Update game state and check for collisions
        if (!rules_.UpdateGameState(snake_, food_, map_)) {
            break;
        }
        
        // Brief pause for visualization
        std::this_thread::sleep_for(std::chrono::milliseconds(200));
    }
    
    // Game over screen
    #ifdef _WIN32
        system("cls");
    #else
        system("clear");
    #endif
    
    std::cout << "Game Over! Final Score: " << snake_.GetPosition().size() - 1 << std::endl;
}