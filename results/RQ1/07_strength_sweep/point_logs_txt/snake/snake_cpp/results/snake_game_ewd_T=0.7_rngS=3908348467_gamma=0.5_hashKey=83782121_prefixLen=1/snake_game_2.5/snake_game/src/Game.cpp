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
 * map, and rules.
 */
Game::Game()
    : snake_(), food_(), map_(), rules_(snake_, food_, map_) {}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the game loop which continuously updates the game state,
 * processes user input, and renders the game.
 */
void Game::run() {
    std::cout << "Welcome to Snake Game!" << std::endl;
    std::cout << "Use WASD keys to control the snake. Press 'q' to quit." << std::endl;
    
    // Main game loop
    while (true) {
        // Draw the current game state
        map_.draw();
        snake_.move();
        
        // Check for collisions
        if (rules_.check_collision()) {
            std::cout << "Game Over! Snake collided with itself or boundary." << std::endl;
            break;
        }
        
        // Check if food was consumed
        if (rules_.check_food_consumption()) {
            snake_.grow();
            food_.consume();
            food_.generate();
        }
        
        // Update game state
        if (!rules_.update_game_state()) {
            std::cout << "Game Over!" << std::endl;
            break;
        }
        
        // Brief pause to control game speed
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
    }
}