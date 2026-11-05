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
 * Initializes all game components including snake, food, map, and rules.
 */
Game::Game()
    : snake_({10, 10}),  // Start snake at position (10, 10)
      food_(),
      map_(20, 20),       // Create a 20x20 game map
      rules_(),
      game_over_(false) {
    // Generate initial food position
    food_.generate(snake_.get_position(), map_.get_width(), map_.get_height());
}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the game loop which handles input, updates game state,
 * checks for collisions, and renders the game.
 */
void Game::run() {
    // Simple game loop with fixed delay for demonstration
    while (!game_over_) {
        // Clear screen (platform dependent)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif

        // Draw the current game state
        map_.draw(snake_.get_position(), food_.get_position());

        // Update game state
        rules_.update_game_state(snake_, food_, map_, game_over_);

        // Small delay to control game speed
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
    }

    // Game over message
    std::cout << "Game Over! Final score: " << snake_.get_length() << std::endl;
}