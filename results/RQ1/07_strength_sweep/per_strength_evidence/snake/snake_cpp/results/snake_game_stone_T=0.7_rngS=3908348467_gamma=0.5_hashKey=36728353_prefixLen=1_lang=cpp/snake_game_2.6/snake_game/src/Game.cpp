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
 * Initializes all game components including the snake, food,
 * map, and rules.
 */
Game::Game()
    : snake_(), food_(), map_(), rules_() {}

/**
 * @brief Runs the main game loop.
 * 
 * This method starts the game and continues running until
 * the game is over. It handles the sequence of operations
 * needed for each frame of the game.
 */
void Game::run() {
  std::cout << "Starting Snake Game...\n";
  
  // Main game loop
  while (rules_.update_game_state(snake_, food_, map_)) {
    // Clear screen (platform dependent)
    #ifdef _WIN32
      system("cls");
    #else
      system("clear");
    #endif
    
    // Draw the current state
    map_.draw();
    
    // Small delay to control game speed
    std::this_thread::sleep_for(std::chrono::milliseconds(500));
    
    // Move the snake
    snake_.move();
    
    // Generate new food if needed
    if (food_.is_consumed()) {
      food_.generate();
    }
  }
  
  std::cout << "Game Over!\n";
}