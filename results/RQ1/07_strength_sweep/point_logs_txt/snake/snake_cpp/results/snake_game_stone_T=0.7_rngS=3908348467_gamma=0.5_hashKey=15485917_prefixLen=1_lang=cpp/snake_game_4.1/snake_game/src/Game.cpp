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
 * Initializes all game components including the snake, food,
 * map, and rules.
 */
Game::Game() {}

/**
 * @brief Runs the main game loop.
 * 
 * This method orchestrates the game execution by repeatedly calling
 * the update cycle which handles movement, collision detection,
 * food consumption, and rendering.
 */
void Game::Run() {
  // Initialize the game components
  snake_.SetDirection({0, 1});  // Start moving upwards
  food_.Generate();
  
  // Main game loop
  while (rules_.UpdateGameState(&snake_, &food_, map_)) {
    // In a more complete implementation, this would handle:
    // 1. Input processing
    // 2. Rendering (drawing the map, snake, food)
    // 3. Frame rate control
    
    // For now, we just call the rules engine to update the state
    // This is where the core game logic would be executed
    
    // In a real game, we might want to add a small delay here
    // to control the game speed
  }
  
  std::cout << "Game Over!" << std::endl;
}