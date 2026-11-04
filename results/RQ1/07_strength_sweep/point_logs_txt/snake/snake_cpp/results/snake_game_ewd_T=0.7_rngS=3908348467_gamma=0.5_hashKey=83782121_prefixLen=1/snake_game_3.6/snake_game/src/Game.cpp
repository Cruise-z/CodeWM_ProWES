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
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"
#include <iostream>

/**
 * @brief Constructs a new Game instance.
 * 
 * Initializes all game components with their default settings.
 */
Game::Game()
    : snake_(new Snake()),
      food_(new Food()),
      map_(new Map()),
      rules_(new Rules()) {
}

/**
 * @brief Runs the main game loop.
 * 
 * This method controls the flow of the game, including updating game state,
 * handling user input, rendering the game, and checking for game over conditions.
 */
void Game::run() {
    // Initialize game state
    food_->generate(*map_, *snake_);
    
    bool game_running = true;
    while (game_running) {
        // Draw the current game state
        map_->draw();
        
        // Move the snake
        snake_->move();
        
        // Check for collisions
        if (rules_->check_boundary_collision(*snake_, *map_) || 
            rules_->check_self_collision(*snake_)) {
            game_running = false;
            break;
        }
        
        // Check if food was consumed
        if (rules_->check_food_consumption(*snake_, *food_)) {
            // Grow the snake
            snake_->grow();
            
            // Generate new food
            food_->generate(*map_, *snake_);
        }
        
        // Update game state
        game_running = rules_->update_game_state(*snake_, *food_, *map_);
        
        // Small delay to make the game visible
        // In a real implementation, this might be replaced with actual game timing
        std::cout << "Press Enter to continue...";
        std::cin.get();
    }
    
    std::cout << "Game Over!" << std::endl;
    
    // Clean up dynamically allocated memory
    delete snake_;
    delete food_;
    delete map_;
    delete rules_;
}