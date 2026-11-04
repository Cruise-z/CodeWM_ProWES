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
        
        // Update game state
        game_running = rules_.updateGameState(snake_, food_, map_);
        
        // In a real implementation, we would handle input here
        // and move the snake accordingly
        
        // Small delay to control game speed (simulated)
        // In a real implementation, this would use platform-specific timing
        // For now, we'll just continue the loop
    }
    
    std::cout << "Game Over!" << std::endl;
}