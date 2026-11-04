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
 * Initializes all game components including the snake, food, map, and rules.
 */
Game::Game() {}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the primary game logic loop which includes updating game state,
 * handling user input, rendering the game, and checking for game over conditions.
 * 
 * @note This method will run until the game reaches a terminal state.
 */
void Game::Run() {
  // Main game loop
  while (true) {
    // Move the snake
    snake_.Move();
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      std::cout << "Game Over! Snake collided with itself or the boundary." << std::endl;
      break;
    }
    
    // Check if food is consumed
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      // Grow the snake
      snake_.Grow();
      
      // Generate new food
      food_.Generate();
    }
    
    // Update game state
    if (!rules_.UpdateGameState(snake_, food_, map_)) {
      std::cout << "Game Over!" << std::endl;
      break;
    }
    
    // Draw the game map
    map_.Draw();
    
    // Display current snake length
    std::cout << "Snake Length: " << snake_.GetLength() << std::endl;
    
    // Brief pause to control game speed
    // In a real implementation, this might be replaced with proper timing
    // For now, we'll just add a simple delay
    #ifdef _WIN32
    Sleep(100);  // Windows sleep
    #else
    usleep(100000);  // Linux/Mac sleep (100ms)
    #endif
  }
}