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
 * Initializes all game components with default settings.
 */
Game::Game()
    : snake_({10, 10}),
      food_({5, 5}),
      map_(20, 20),
      rules_(),
      game_over_(false) {
}

/**
 * @brief Runs the main game loop.
 * 
 * This method orchestrates the game execution, including updating
 * game state, handling user input, rendering the game, and checking
 * for game over conditions.
 */
void Game::Run() {
    // In a full implementation, this would contain the main game loop
    // with input handling, rendering, and game state updates
    // For now, we'll just simulate a basic game flow
    
    std::cout << "Starting Snake Game..." << std::endl;
    
    // Simulate a few game steps
    snake_.Move();
    rules_.UpdateGameState(snake_, food_, map_, game_over_);
    
    std::cout << "Game ended." << std::endl;
}