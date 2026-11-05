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
Game::Game() : snake_(), food_(), map_(), rules_() {
    // Initialize food at a random position
    food_.Generate(map_.GetWidth(), map_.GetHeight());
}

/**
 * @brief Run the main game loop.
 *
 * This method initializes the game components and starts
 * the main game execution cycle.
 */
void Game::Run() {
    std::cout << "Starting Snake Game..." << std::endl;
    
    // Initial draw
    map_.Draw();
    std::cout << "Use WASD keys to control the snake. Press 'q' to quit." << std::endl;
    
    // Simple game loop
    bool game_over = false;
    while (!game_over) {
        // In a real implementation, this would handle input
        // For now, we'll just simulate movement
        
        // Move the snake
        snake_.Move(0, 1);  // Move down for demonstration
        
        // Check for collisions
        if (rules_.CheckCollision(snake_, map_)) {
            game_over = true;
            std::cout << "Game Over! Snake collided with boundary or itself." << std::endl;
            break;
        }
        
        // Check if food is consumed
        if (rules_.CheckFoodConsumption(snake_, food_)) {
            snake_.Grow();
            food_.Generate(map_.GetWidth(), map_.GetHeight());
        }
        
        // Update game state
        rules_.UpdateGameState(snake_, food_, map_);
        
        // Draw the updated game state
        map_.Draw();
        
        // Brief pause for visualization
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
    }
}