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
 * @brief Constructs a new Game instance with default settings.
 */
Game::Game() 
    : snake_(Position(10, 10)),
      food_(Position(15, 15)),
      map_(20, 20),
      rules_() {
}

/**
 * @brief Runs the main game loop until the game ends.
 */
void Game::run() {
    bool game_running = true;
    
    while (game_running) {
        // Draw the current state of the game
        map_.draw();
        
        // Move the snake
        snake_.move(Direction::RIGHT);
        
        // Check for food consumption
        if (rules_.checkFoodConsumption(snake_, food_)) {
            // Grow the snake
            snake_.grow();
            
            // Generate new food
            food_.generate(map_.getWidth(), map_.getHeight());
        }
        
        // Update game state and check for collisions
        game_running = rules_.updateGameState(snake_, food_, map_);
    }
    
    std::cout << "Game Over!" << std::endl;
}