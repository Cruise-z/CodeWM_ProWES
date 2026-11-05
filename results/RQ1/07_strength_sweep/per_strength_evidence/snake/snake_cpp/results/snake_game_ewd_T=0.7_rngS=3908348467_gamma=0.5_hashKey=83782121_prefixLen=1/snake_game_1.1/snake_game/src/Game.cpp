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
 */
Game::Game()
    : snake_(),
      food_(),
      map_(),
      rules_(snake_, food_, map_) {}

/**
 * @brief Runs the main game loop.
 * 
 * This method orchestrates the game flow by updating game state,
 * checking for collisions, handling food consumption, and rendering
 * the game screen until the game ends.
 */
void Game::Run() {
  // Generate initial food
  food_.Generate();
  
  // Main game loop
  while (true) {
    // Clear screen (platform dependent)
    #ifdef _WIN32
        system("cls");
    #else
        system("clear");
    #endif
    
    // Draw the game map
    map_.Draw();
    
    // Draw the snake
    snake_.Draw();
    
    // Draw the food
    food_.Draw();
    
    // Move the snake
    snake_.Move();
    
    // Check for collisions
    if (rules_.CheckCollision()) {
      std::cout << "Game Over! Snake collided." << std::endl;
      break;
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption()) {
      // Grow the snake
      snake_.Grow();
      
      // Generate new food
      food_.Generate();
    }
    
    // Update game state
    if (!rules_.UpdateGameState()) {
      std::cout << "Game Over!" << std::endl;
      break;
    }
    
    // Small delay to control game speed
    std::this_thread::sleep_for(std::chrono::milliseconds(500));
  }
}