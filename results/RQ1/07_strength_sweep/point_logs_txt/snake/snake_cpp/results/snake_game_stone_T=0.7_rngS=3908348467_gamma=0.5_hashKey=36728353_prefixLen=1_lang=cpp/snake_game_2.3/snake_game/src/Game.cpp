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
 * Initializes all game components including the snake, food,
 * map, and rules with default settings.
 */
Game::Game()
    : snake_(Position{10, 10}),
      food_(),
      map_(),
      rules_() {
    // Generate initial food position
    food_.generate(map_, snake_);
}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the game lifecycle, handling input, updating game state,
 * rendering, and checking for game over conditions until the game ends.
 */
void Game::run() {
    std::cout << "Welcome to Snake Game!" << std::endl;
    std::cout << "Use WASD keys to control the snake." << std::endl;
    std::cout << "Press any key to start..." << std::endl;
    std::cin.get();
    
    // Initial draw
    map_.draw();
    std::cout << "Score: 0" << std::endl;
    
    // Main game loop
    while (true) {
        // Process input (simplified for this example)
        // In a real implementation, this would read actual keyboard input
        
        // Move the snake
        snake_.move(Direction::UP); // Default movement, would be controlled by input
        
        // Update game state
        GameState state = rules_.update_game_state(snake_, food_, map_);
        
        // Check if game is over
        if (state == GameState::GAME_OVER) {
            std::cout << "Game Over! Final Score: " << calculate_score() << std::endl;
            break;
        }
        
        // Check if food was consumed
        if (rules_.check_food_consumption(snake_, food_)) {
            // Grow snake and generate new food
            snake_.grow();
            food_.generate(map_, snake_);
        }
        
        // Draw updated game state
        map_.draw();
        std::cout << "Score: " << calculate_score() << std::endl;
        
        // Add delay for visibility
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
    }
}

/**
 * @brief Calculates the current score based on snake length.
 * 
 * @return The current score
 */
int Game::calculate_score() const {
    return static_cast<int>(snake_.get_body().size()) - 1; // Subtract 1 for initial snake size
}