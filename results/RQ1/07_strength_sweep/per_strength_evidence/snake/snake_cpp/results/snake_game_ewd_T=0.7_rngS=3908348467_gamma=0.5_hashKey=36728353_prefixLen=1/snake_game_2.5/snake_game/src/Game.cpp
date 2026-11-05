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
#include <thread>
#include <chrono>

/**
 * @brief Constructs a new Game instance.
 * 
 * Initializes all game components including snake, food, map, and rules.
 */
Game::Game()
    : snake_(),
      food_(),
      map_(20, 20),
      rules_(map_) {
}

/**
 * @brief Runs the main game loop.
 * 
 * This method orchestrates the game execution by calling the appropriate
 * methods on the game components in the correct order.
 */
void Game::run() {
  // Initial food generation
  food_.generate(map_);
  
  // Main game loop
  while (true) {
    // Clear screen (platform dependent)
    #ifdef _WIN32
      system("cls");
    #else
      system("clear");
    #endif
    
    // Draw the current state of the map
    map_.draw();
    
    // Move the snake
    // For demo purposes, we'll move right continuously
    // In a real implementation, this would be controlled by user input
    snake_.move({1, 0});
    
    // Check for collisions
    if (rules_.checkCollision(snake_)) {
      std::cout << "Game Over! Snake collided." << std::endl;
      break;
    }
    
    // Check for food consumption
    if (rules_.checkFoodConsumption(snake_, food_)) {
      // Grow the snake
      snake_.grow();
      
      // Generate new food
      food_.generate(map_);
    }
    
    // Update game state
    rules_.updateGameState(snake_, food_, map_);
    
    // Brief pause to control game speed
    std::this_thread::sleep_for(std::chrono::milliseconds(500));
  }
}