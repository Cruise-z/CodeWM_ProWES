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
 * @brief Constructs a new Game instance.
 * 
 * Initializes all game components including the snake, food, map, and rules.
 */
Game::Game() : snake_(std::make_pair(10, 10)), food_(), map_(), rules_() {
    // Initialize the game with default values
    food_.generate(map_);
}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the primary game loop which handles input, updates game state,
 * checks collisions, and renders the game. The loop continues until the
 * game ends.
 */
void Game::run() {
    bool game_over = false;
    Direction current_direction = Direction::RIGHT;
    
    while (!game_over) {
        // In a real implementation, this would handle input
        // For this simplified version, we'll just move the snake automatically
        
        // Move the snake
        snake_.move(current_direction);
        
        // Check for food consumption
        if (rules_.check_food_consumption(snake_, food_)) {
            // Grow the snake
            snake_.grow();
            
            // Generate new food
            food_.generate(map_);
        }
        
        // Update game state (check collisions, etc.)
        game_over = !rules_.update_game_state(snake_, food_, map_, game_over);
        
        // Draw the map (simplified for this example)
        map_.draw();
        
        // Display snake position
        auto head_pos = snake_.getHeadPosition();
        std::cout << "Snake head position: (" << head_pos.first << ", " << head_pos.second << ")" << std::endl;
        
        // Small delay to make the game visible
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
    }
    
    std::cout << "Game Over!" << std::endl;
}