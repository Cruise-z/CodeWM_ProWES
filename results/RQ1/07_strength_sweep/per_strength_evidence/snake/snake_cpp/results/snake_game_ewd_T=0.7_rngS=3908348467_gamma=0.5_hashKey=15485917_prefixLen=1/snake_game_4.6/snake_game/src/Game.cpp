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
#include <stdexcept>

/**
 * @brief Constructs a new Game instance.
 * 
 * Initializes all game components including snake, food, map, and rules.
 * Sets up the initial game state.
 */
Game::Game() : snake_(Point{5, 5}), 
               food_(map_, snake_), 
               map_(10, 10), 
               rules_() {}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the game loop which handles user input, updates game state,
 * checks collisions, and renders the game.
 * 
 * @throws std::runtime_error if an unrecoverable error occurs during gameplay
 */
void Game::run() {
    // In a real implementation, this would handle user input,
    // update game state, check collisions, and render the game.
    // For this simplified version, we'll just demonstrate the basic flow.
    
    try {
        // Initialize game state
        snake_.move(Direction::RIGHT);
        
        // Check if food was consumed
        if (rules_.check_food_consumption(snake_, food_)) {
            snake_.grow();
            food_.generate(map_, snake_);
        }
        
        // Check for collisions
        if (rules_.check_boundary_collision(snake_, map_) || 
            rules_.check_self_collision(snake_)) {
            throw std::runtime_error("Game Over: Collision detected!");
        }
        
        // Update game state
        if (!rules_.update_game_state(snake_, food_, map_)) {
            throw std::runtime_error("Game Over: Game state update failed!");
        }
        
        // Draw the map (placeholder for rendering logic)
        map_.draw();
        
    } catch (const std::exception& e) {
        throw std::runtime_error("Error during game execution: " + std::string(e.what()));
    }
}