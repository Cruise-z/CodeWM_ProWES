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
Game::Game() : snake_(Point(5, 5)), 
               food_(10, 10, snake_), 
               map_(10, 10),
               rules_() {}

/**
 * @brief Runs the main game loop.
 * 
 * This method orchestrates the game execution, including updating game
 * state, checking collisions, and handling user input.
 */
void Game::run() {
    // Simple game loop - in a real implementation, this would handle
    // user input and timing more sophisticatedly
    while (true) {
        // Move the snake (in a real game, this would respond to input)
        snake_.move(Direction::RIGHT);
        
        // Check for collisions or food consumption
        if (rules_.checkCollision(snake_, map_)) {
            std::cout << "Game Over! Snake collided with boundary." << std::endl;
            break;
        }
        
        if (rules_.checkFoodConsumption(snake_, food_)) {
            // Grow the snake and generate new food
            snake_.grow();
            food_.generate(map_.getWidth(), map_.getHeight(), snake_);
        }
        
        // Update game state
        if (!rules_.updateGameState(snake_, food_, map_)) {
            std::cout << "Game Over!" << std::endl;
            break;
        }
        
        // Draw the current state
        map_.draw();
        std::cout << "Snake length: " << snake_.getLength() << std::endl;
        std::cout << "Food position: (" << food_.getPosition().x << ", " 
                  << food_.getPosition().y << ")" << std::endl;
        
        // Small delay to make the game visible
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
    }
}