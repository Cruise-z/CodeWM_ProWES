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
 * @brief Construct a new Game object.
 */
Game::Game() : snake_(), food_(), map_(), rules_() {}

/**
 * @brief Run the main game loop.
 *
 * This method initializes the game components and runs the main loop
 * until the game ends.
 */
void Game::Run() {
    // Initialize food at a random position
    food_.Generate(map_.GetWidth() - 1, map_.GetHeight() - 1);
    
    // Game loop
    int score = 0;
    bool game_running = true;
    
    while (game_running) {
        // Clear screen (platform-specific)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the current state of the map
        map_.Draw();
        
        // Display score
        std::cout << "Score: " << score << std::endl;
        
        // Move the snake
        snake_.Move(1, 0);  // Move right by default for demo
        
        // Check for food consumption
        if (rules_.CheckFoodConsumption(snake_, food_)) {
            snake_.Grow();
            food_.Consume();
            score += 10;
        }
        
        // Generate new food if needed
        if (food_.IsConsumed()) {
            food_.Generate(map_.GetWidth() - 1, map_.GetHeight() - 1);
        }
        
        // Update game state and check for collisions
        game_running = rules_.UpdateGameState(snake_, food_, map_, score);
        
        // Pause briefly to control game speed
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
    }
    
    // Game over message
    std::cout << "Game Over! Final Score: " << score << std::endl;
}