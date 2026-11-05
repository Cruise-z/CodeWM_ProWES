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
 * Initializes all game components including the snake, food, map, and rules.
 * Sets up the initial game state.
 */
Game::Game()
    : snake_(),
      food_(),
      map_(),
      rules_(),
      game_over_(false) {
  // Generate initial food position
  food_.Generate(map_, snake_);
}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the primary game loop which handles input processing,
 * updating game state, rendering, and checking for game over conditions.
 * This method continues until the game reaches its end state.
 */
void Game::Run() {
  // Main game loop
  while (!game_over_) {
    // Clear screen (platform dependent)
    #ifdef _WIN32
      system("cls");
    #else
      system("clear");
    #endif

    // Draw the current game state
    map_.Draw();
    snake_.GetPosition();  // This might be used for drawing in a real implementation
    food_.GetPosition();   // This might be used for drawing in a real implementation

    // In a real implementation, this would handle user input
    // For now, we'll just simulate movement
    snake_.Move(Direction::RIGHT);
    
    // Update game state based on rules
    game_over_ = !rules_.UpdateGameState(snake_, food_, map_);

    // Small delay to control game speed
    std::this_thread::sleep_for(std::chrono::milliseconds(500));
  }

  // Display game over message
  std::cout << "Game Over!" << std::endl;
}