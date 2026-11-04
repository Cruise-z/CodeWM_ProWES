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
    : snake_(Point(10, 10)),
      food_(map_),
      is_running_(true) {
}

/**
 * @brief Runs the main game loop.
 * 
 * This method orchestrates the game flow by calling the necessary methods
 * on the game components in the correct order.
 */
void Game::run() {
    while (is_running_) {
        // Draw the current game state
        map_.draw(snake_, food_);
        
        // Check for collisions
        if (rules_.checkCollision(snake_, map_)) {
            is_running_ = false;
            break;
        }
        
        // Check for food consumption
        if (rules_.checkFoodConsumption(snake_, food_)) {
            snake_.grow();
            food_.generate(snake_, map_);
        }
        
        // Move the snake
        // Note: In a real implementation, this would be driven by input
        // For now, we'll just move in a fixed pattern for demonstration
        static Direction move_dir = Direction::RIGHT;
        snake_.move(move_dir);
        
        // Update game state
        is_running_ = rules_.updateGameState(snake_, food_, map_);
        
        // Small delay to control game speed (simulated)
        // In a real implementation, this would be replaced with proper timing
        #ifdef _WIN32
            Sleep(100);  // Windows sleep
        #else
            usleep(100000);  // Unix sleep (microseconds)
        #endif
    }
    
    std::cout << "Game Over!" << std::endl;
}