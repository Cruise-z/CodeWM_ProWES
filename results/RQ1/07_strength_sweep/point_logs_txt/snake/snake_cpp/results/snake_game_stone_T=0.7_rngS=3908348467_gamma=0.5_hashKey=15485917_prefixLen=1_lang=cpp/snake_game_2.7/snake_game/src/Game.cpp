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
Game::Game()
    : snake_(),
      food_(),
      map_(20, 20),  // Default map size
      rules_() {
    // Initialize food at a random position
    food_.generate(map_.get_width(), map_.get_height());
}

/**
 * @brief Runs the main game loop.
 * 
 * This method orchestrates the game execution, including updating game state,
 * handling user input, rendering the game, and checking for game over conditions.
 * The loop continues until the game ends.
 */
void Game::run() {
    std::cout << "Welcome to Snake Game!\n";
    std::cout << "Use WASD keys to control the snake.\n";
    std::cout << "Press 'q' to quit.\n\n";
    
    // Initial draw
    map_.draw();
    std::cout << "Snake length: " << snake_.get_length() << "\n";
    
    // Simple game loop
    while (true) {
        // In a real implementation, this would handle user input
        // For now, we'll just simulate movement
        
        // Move the snake
        snake_.move(Direction::RIGHT);  // Simplified movement
        
        // Check for collisions
        if (rules_.check_collision(snake_, map_)) {
            std::cout << "Game Over! Snake collided with wall or itself.\n";
            break;
        }
        
        // Check for food consumption
        if (rules_.check_food_consumption(snake_, food_)) {
            // Grow the snake
            snake_.grow();
            
            // Generate new food
            food_.generate(map_.get_width(), map_.get_height());
            
            std::cout << "Food eaten! Snake length: " << snake_.get_length() << "\n";
        }
        
        // Update game state
        if (!rules_.update_game_state(snake_, food_, map_)) {
            std::cout << "Game Over!\n";
            break;
        }
        
        // Draw the updated game state
        map_.draw();
        std::cout << "Snake length: " << snake_.get_length() << "\n";
        
        // Small delay to make the game visible
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
    }
}