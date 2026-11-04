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
 * Initializes all game components including the snake, food, map, and rules.
 */
Game::Game()
    : snake_(),
      food_(),
      map_(),
      rules_(),
      game_running_(true) {
}

/**
 * @brief Run the main game loop.
 * 
 * This method orchestrates the game execution, calling the necessary
 * methods on the game components in the correct sequence to run a full game.
 */
void Game::Run() {
    // Generate initial food
    food_.Generate();
    
    while (game_running_) {
        // Clear screen (placeholder for actual rendering)
        std::cout << "\033[2J\033[1;1H"; // ANSI escape codes to clear screen and move cursor
        
        // Draw the map
        map_.Draw();
        
        // Move the snake
        snake_.Move(Direction::RIGHT); // Placeholder direction, would be controlled by input in real implementation
        
        // Check for collisions
        if (rules_.CheckCollision(snake_, map_)) {
            game_running_ = false;
            break;
        }
        
        // Check for food consumption
        if (rules_.CheckFoodConsumption(snake_, food_)) {
            snake_.Grow();
            food_.Consume();
            food_.Generate();
        }
        
        // Update game state
        game_running_ = rules_.UpdateGameState(snake_, food_, map_, game_running_);
        
        // Small delay to control game speed (placeholder)
        // In a real implementation, this would use proper timing mechanisms
        #ifdef _WIN32
            Sleep(100);  // Windows sleep in milliseconds
        #else
            usleep(100000);  // Linux sleep in microseconds
        #endif
    }
    
    std::cout << "Game Over!" << std::endl;
}