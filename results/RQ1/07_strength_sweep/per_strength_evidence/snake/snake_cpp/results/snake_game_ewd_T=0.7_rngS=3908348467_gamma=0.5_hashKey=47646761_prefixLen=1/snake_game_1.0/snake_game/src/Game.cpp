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
 * The game map size is set to 20x20 cells by default.
 */
Game::Game()
    : snake_(Point{10, 10}, Direction::RIGHT),
      food_(map_),
      rules_() {
}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the game loop which handles input, updates game state,
 * and renders the game display until the game ends.
 * 
 * @throws std::exception if an error occurs during game execution.
 */
void Game::Run() {
  // Game loop
  while (true) {
    // Clear screen (platform-specific)
    #ifdef _WIN32
      system("cls");
    #else
      system("clear");
    #endif
    
    // Draw the game map
    map_.Draw();
    
    // Draw the snake
    // In a real implementation, this would draw the snake on the map
    std::cout << "Snake head at: (" << snake_.GetHead().first << ", " 
              << snake_.GetHead().second << ")" << std::endl;
    
    // Draw the food
    // In a real implementation, this would draw the food on the map
    if (food_.IsAvailable()) {
      std::cout << "Food at: (" << food_.GetPosition().first << ", " 
                << food_.GetPosition().second << ")" << std::endl;
    } else {
      std::cout << "Food consumed!" << std::endl;
    }
    
    // Update game state
    bool game_continue = rules_.UpdateGameState(snake_, food_, map_);
    
    // Check if game is over
    if (!game_continue) {
      std::cout << "Game Over!" << std::endl;
      break;
    }
    
    // Small delay to control game speed
    std::this_thread::sleep_for(std::chrono::milliseconds(500));
    
    // In a real implementation, this would handle user input
    // For now, we'll just simulate movement
    snake_.Move();
    
    // Regenerate food if needed
    if (!food_.IsAvailable()) {
      food_.Generate(map_, snake_);
    }
  }
}