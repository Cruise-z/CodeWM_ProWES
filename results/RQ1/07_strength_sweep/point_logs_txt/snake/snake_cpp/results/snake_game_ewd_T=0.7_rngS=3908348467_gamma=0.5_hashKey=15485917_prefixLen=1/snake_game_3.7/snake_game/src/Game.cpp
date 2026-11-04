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
 * Initializes all game components with default values.
 */
Game::Game() 
    : snake_(Position(10, 10)),
      food_(Position(15, 15)),
      map_(20, 20),
      rules_() {
}

/**
 * @brief Runs the main game loop.
 * 
 * This method orchestrates the game execution, including handling
 * user input, updating game state, and rendering the game world.
 * The loop continues until the game ends.
 */
void Game::run() {
    std::cout << "Welcome to Snake Game!" << std::endl;
    std::cout << "Use WASD keys to control the snake." << std::endl;
    std::cout << "Press 'q' to quit." << std::endl;
    
    // Initial draw
    map_.draw();
    std::cout << "Score: 0" << std::endl;
    
    while (true) {
        // In a real implementation, this would handle user input
        // For this simplified version, we'll just simulate movement
        
        // Move the snake
        snake_.move(Direction::RIGHT);
        
        // Check for food consumption
        if (rules_.checkFoodConsumption(snake_, food_)) {
            snake_.grow();
            food_.consume();
            food_.generate(snake_, map_);
        }
        
        // Check for collisions
        if (rules_.checkCollision(snake_, map_)) {
            std::cout << "Game Over! Snake collided with wall." << std::endl;
            break;
        }
        
        // Update game state
        if (!rules_.updateGameState(snake_, food_, map_)) {
            std::cout << "Game Over!" << std::endl;
            break;
        }
        
        // Draw updated game state
        map_.draw();
        std::cout << "Score: " << snake_.getPosition().x + snake_.getPosition().y << std::endl;
        
        // Small delay to make the game playable
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
    }
}