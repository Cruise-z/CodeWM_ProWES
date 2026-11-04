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

Game::Game()
    : snake_(),
      food_(),
      map_(),
      rules_() {
  // Initialize game components
  food_.generate();
}

void Game::run() {
  // Main game loop
  while (true) {
    // Process user input (placeholder for actual input handling)
    // In a real implementation, this would read keyboard input
    
    // Update game state
    bool game_continue = rules_.updateGameState(snake_, food_, map_);
    
    // If game should end, break the loop
    if (!game_continue) {
      break;
    }
    
    // Render the game (placeholder for actual rendering)
    map_.draw();
    std::cout << "Snake length: " << snake_.getLength() << std::endl;
    
    // Small delay to control game speed (placeholder)
    // In a real implementation, this would use a timer
  }
  
  std::cout << "Game Over!" << std::endl;
}