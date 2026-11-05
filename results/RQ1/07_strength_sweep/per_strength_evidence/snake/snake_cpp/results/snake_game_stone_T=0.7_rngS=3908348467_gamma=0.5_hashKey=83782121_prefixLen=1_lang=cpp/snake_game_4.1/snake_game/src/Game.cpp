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
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"
#include <iostream>

/**
 * @brief Construct a new Game object
 */
Game::Game()
    : snake_(new Snake()),
      food_(new Food()),
      map_(new Map()),
      rules_(new Rules()),
      is_running_(true) {
}

/**
 * @brief Destroy the Game object
 */
Game::~Game() {
    delete snake_;
    delete food_;
    delete map_;
    delete rules_;
}

/**
 * @brief Run the main game loop
 * 
 * This method controls the overall game flow, calling
 * necessary updates and rendering functions.
 */
void Game::run() {
    // Initialize game state
    food_->generate(10, 10);  // Generate initial food at fixed position
    
    while (is_running_) {
        // Clear screen (implementation depends on terminal)
        std::cout << "\033[2J\033[1;1H";  // ANSI escape codes for clear screen
        
        // Draw the game map
        map_->draw();
        
        // Draw the snake
        std::cout << "Snake at (" << snake_->getX() << ", " << snake_->getY() << ")" << std::endl;
        
        // Draw the food
        std::cout << "Food at (" << food_->getX() << ", " << food_->getY() << ")" << std::endl;
        
        // Process game rules and update state
        is_running_ = rules_->updateGameState(*snake_, *food_, *map_);
        
        // Simple delay for demonstration purposes
        // In a real game, this would be replaced with proper timing mechanisms
        for (volatile int i = 0; i < 100000000; ++i) {}
    }
}