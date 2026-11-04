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
 * @brief Constructs a new Game instance.
 * 
 * Initializes the game components with default settings.
 */
Game::Game()
    : snake_(Point{10, 10}),  // Start snake at center of map
      food_(),
      map_(20, 20),           // Default 20x20 map
      rules_() {
}

/**
 * @brief Runs the main game loop.
 * 
 * This method starts the game and continues running until the game ends.
 * It handles the game flow by updating the snake, checking collisions,
 * generating food, and managing the game state.
 */
void Game::run() {
    // Generate initial food
    food_.generate(map_);
    
    while (rules_.update_game_state(snake_, food_, map_)) {
        // In a real implementation, this would handle input, rendering, etc.
        // For now, we just simulate the game loop
        std::cout << "Game running..." << std::endl;
        
        // Simple simulation: move snake and check state
        snake_.move(Direction::RIGHT);
        
        // Break after a few iterations for demonstration
        static int iterations = 0;
        if (++iterations > 10) {
            break;
        }
    }
    
    std::cout << "Game ended." << std::endl;
}