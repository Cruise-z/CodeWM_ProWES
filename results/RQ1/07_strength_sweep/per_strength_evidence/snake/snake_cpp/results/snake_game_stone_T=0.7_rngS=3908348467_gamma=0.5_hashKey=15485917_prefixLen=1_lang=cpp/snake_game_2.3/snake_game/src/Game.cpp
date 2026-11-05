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
 * Initializes all game components including the snake, food, map, and rules.
 * Sets up the initial game state.
 */
Game::Game()
    : snake_(Point{10, 10}),  // Start snake in the middle of the default map
      food_(Point{20, 20}),   // Initialize food at a fixed position
      map_(20, 20),           // Default map size
      rules_() {
}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the game loop which handles user input, updates game state,
 * checks for collisions, and renders the game screen until the game ends.
 */
void Game::run() {
    // In a real implementation, this would handle user input, timing, and rendering
    // For this minimal implementation, we'll just demonstrate the basic flow
    
    std::cout << "Starting Snake Game..." << std::endl;
    map_.draw();
    
    // Simple demonstration loop
    for (int i = 0; i < 5; ++i) {
        std::cout << "Game tick " << i + 1 << std::endl;
        
        // Move the snake
        snake_.move();
        
        // Check for food consumption
        if (rules_.check_food_consumption(snake_, food_)) {
            snake_.grow();
            food_.consume();
            // Generate new food after consumption
            food_.generate(snake_, Point{map_.get_width(), map_.get_height()});
        }
        
        // Check for collisions
        if (rules_.check_collision(snake_, map_)) {
            std::cout << "Collision detected! Game Over." << std::endl;
            break;
        }
        
        // Update game state
        GameState state = rules_.update_game_state(snake_, food_, map_);
        if (state == GameState::GAME_OVER) {
            std::cout << "Game Over!" << std::endl;
            break;
        }
        
        // Small delay to visualize the game
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
    }
    
    std::cout << "Game ended." << std::endl;
}