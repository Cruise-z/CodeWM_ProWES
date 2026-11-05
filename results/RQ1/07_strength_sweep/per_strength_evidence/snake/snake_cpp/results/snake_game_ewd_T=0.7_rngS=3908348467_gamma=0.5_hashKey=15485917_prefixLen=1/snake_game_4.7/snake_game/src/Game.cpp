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
 * Initializes all game components including the snake, food, map, and rules.
 * Sets up the initial game state.
 */
Game::Game()
    : snake_(Point{10, 10}),  // Initialize snake at center of map
      food_(map_),             // Initialize food with map reference
      map_(20, 20),            // Initialize map with 20x20 cells
      rules_() {
    // Generate initial food position after snake is initialized
    food_.generate(snake_, map_);
}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the primary game loop which handles user input,
 * updates game state, and renders the game screen until the game ends.
 * 
 * @throws std::runtime_error If the game encounters an unrecoverable error.
 */
void Game::run() {
    // In a full implementation, this would handle user input and game loop
    // For this simplified version, we'll just demonstrate the core mechanics
    
    try {
        // Draw initial game state
        map_.draw();
        
        // Display initial snake and food
        std::cout << "Snake head position: (" << snake_.getHead().x << ", " 
                  << snake_.getHead().y << ")" << std::endl;
        std::cout << "Food position: (" << food_.getPosition().x << ", " 
                  << food_.getPosition().y << ")" << std::endl;
        
        // Simulate one move
        snake_.move();
        std::cout << "After move, snake head position: (" << snake_.getHead().x << ", " 
                  << snake_.getHead().y << ")" << std::endl;
        
        // Check for food consumption
        if (rules_.check_food_consumption(snake_, food_)) {
            snake_.grow();
            food_.consume();
            std::cout << "Food consumed! Snake grew." << std::endl;
            
            // Generate new food
            food_.generate(snake_, map_);
        }
        
        // Check for collisions
        if (rules_.check_collision(snake_, map_)) {
            std::cout << "Collision detected! Game Over." << std::endl;
            return;
        }
        
        // Update game state
        if (!rules_.update_game_state(snake_, food_, map_)) {
            std::cout << "Game ended." << std::endl;
            return;
        }
        
        // Draw updated game state
        map_.draw();
        
    } catch (const std::exception& e) {
        throw std::runtime_error("Game execution error: " + std::string(e.what()));
    }
}