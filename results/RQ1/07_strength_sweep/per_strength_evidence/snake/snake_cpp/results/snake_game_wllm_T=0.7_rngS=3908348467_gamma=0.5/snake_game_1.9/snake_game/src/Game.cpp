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
 * Initializes all game components with default settings.
 */
Game::Game()
    : snake_({10, 10}),
      food_(),
      map_(20, 20),
      rules_() {}

/**
 * @brief Runs the main game loop.
 * 
 * This method contains the primary game loop that updates
 * the game state, handles user input, and renders the game.
 * The loop continues until the game ends.
 */
void Game::Run() {
    bool game_over = false;
    
    // Initialize food position
    food_.Generate(map_);
    
    while (!game_over) {
        // Clear screen (simple approach)
        std::cout << "\033[2J\033[1;1H";
        
        // Draw the game state
        map_.Draw();
        snake_.Move();
        
        // Check for collisions
        if (rules_.CheckCollision(snake_, map_)) {
            game_over = true;
            break;
        }
        
        // Check for food consumption
        if (rules_.CheckFoodConsumption(snake_, food_)) {
            snake_.Grow();
            food_.Generate(map_);
        }
        
        // Update game state
        rules_.UpdateGameState(snake_, food_, map_, game_over);
        
        // Small delay to control game speed
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
    }
    
    // Game over message
    std::cout << "Game Over! Snake length: " << snake_.GetLength() << std::endl;
}