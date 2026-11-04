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
 * @brief Construct a new Game object
 */
Game::Game() {}

/**
 * @brief Run the main game loop
 * 
 * This method contains the primary game logic loop
 * that updates the game state and renders the game.
 */
void Game::run() {
    // Initialize game components
    food_.generate(map_);
    
    // Simple game loop
    while (true) {
        // In a real implementation, this would handle input, update state,
        // and render the game. For now, we'll just demonstrate the flow.
        
        // Check for collisions
        if (rules_.check_collision(snake_, map_)) {
            std::cout << "Game Over! Snake collided.\n";
            break;
        }
        
        // Check for food consumption
        if (rules_.check_food_consumption(snake_, food_)) {
            snake_.grow();
            food_.consume();
            food_.generate(map_);
        }
        
        // Update game state
        if (!rules_.update_game_state(snake_, food_, map_)) {
            std::cout << "Game Over!\n";
            break;
        }
        
        // For demo purposes, we'll just print the current state
        std::cout << "Snake length: " << snake_.get_position().size() << "\n";
        std::cout << "Food position: (" << food_.get_position().first 
                  << ", " << food_.get_position().second << ")\n";
        
        // Brief pause to simulate game speed
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
        
        // In a full implementation, this would clear screen and redraw
        // For now, we'll just break after one iteration for testing purposes
        break;
    }
}