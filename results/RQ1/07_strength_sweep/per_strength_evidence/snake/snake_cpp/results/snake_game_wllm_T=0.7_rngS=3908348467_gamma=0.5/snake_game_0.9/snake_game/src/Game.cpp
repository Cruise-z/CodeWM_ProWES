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
 * The game map is created with standard dimensions.
 */
Game::Game()
    : snake_(Point(10, 10)),
      food_(Point(15, 15)),
      map_(20, 20),
      rules_() {
}

/**
 * @brief Runs the main game loop.
 * 
 * This method orchestrates the game execution, handling the sequence
 * of operations including snake movement, food generation, collision
 * checking, and game state updates until the game ends.
 */
void Game::Run() {
    // Initial food generation
    food_.Generate(map_, snake_);
    
    // Simple game loop with a delay for visualization
    while (true) {
        // Move the snake
        snake_.Move(Direction::RIGHT);  // For demo purposes, always move right
        
        // Check for collisions
        if (rules_.CheckCollision(snake_, map_)) {
            std::cout << "Game Over! Snake collided.\n";
            break;
        }
        
        // Check for food consumption
        if (rules_.CheckFoodConsumption(snake_, food_)) {
            // Grow the snake
            snake_.Grow();
            
            // Generate new food
            food_.Generate(map_, snake_);
        }
        
        // Update game state
        rules_.UpdateGameState(snake_, food_, map_);
        
        // Brief pause for visualization
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
    }
}