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
 * Sets up the initial game state.
 */
Game::Game()
    : snake_({10, 10}),  // Start snake at center of map
      food_(),
      map_(20, 20),       // Default map size 20x20
      rules_(),
      game_over_(false) {
    // Generate initial food position
    food_.generate(snake_.get_position(), map_.get_width(), map_.get_height());
}

/**
 * @brief Runs the main game loop.
 * 
 * This method contains the primary game loop that continues until the game
 * ends. It handles user input, updates game state, and renders the game.
 * 
 * @return bool True if the game exited normally, false otherwise.
 */
bool Game::run() {
    std::cout << "Welcome to Snake Game!" << std::endl;
    std::cout << "Use WASD keys to control the snake." << std::endl;
    std::cout << "Press 'q' to quit." << std::endl;
    
    while (!game_over_) {
        // In a real implementation, this would handle input
        // For now, we'll just simulate movement
        
        // Move the snake
        snake_.move();
        
        // Check for collisions
        if (rules_.check_collision(snake_, map_)) {
            game_over_ = true;
            break;
        }
        
        // Check for food consumption
        if (rules_.check_food_consumption(snake_, food_)) {
            // Grow the snake
            snake_.grow();
            
            // Generate new food
            food_.generate(snake_.get_position(), map_.get_width(), map_.get_height());
        }
        
        // Update game state
        game_over_ = !rules_.update_game_state(snake_, food_, map_);
        
        // Draw the current state (in a real implementation, this would render to screen)
        map_.draw();
        std::cout << "Snake length: " << snake_.get_position().size() << std::endl;
        std::cout << "Food position: (" << food_.get_position()[0] << ", " << food_.get_position()[1] << ")" << std::endl;
        std::cout << "Snake position: (" << snake_.get_position()[0] << ", " << snake_.get_position()[1] << ")" << std::endl;
        
        // Simulate game speed
        // In a real implementation, this would use sleep or timing mechanisms
        // For simplicity, we'll just add a delay here
        for (volatile int i = 0; i < 1000000; ++i); // Simple busy wait
    }
    
    std::cout << "Game Over! Final score: " << snake_.get_position().size() << std::endl;
    return true;
}