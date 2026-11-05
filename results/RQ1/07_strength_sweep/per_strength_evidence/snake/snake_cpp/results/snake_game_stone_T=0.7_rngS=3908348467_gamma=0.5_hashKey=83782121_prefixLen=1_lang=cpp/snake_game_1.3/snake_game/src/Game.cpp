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
 * Initializes all game components including Snake, Food, Map, and Rules.
 * Sets up the initial game state.
 */
Game::Game()
    : snake_(), food_(), map_(), rules_(), is_running_(true) {
  // Initialize food at a valid position
  food_.Generate();
}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the primary game loop which handles input processing,
 * updating game state, rendering, and checking for game over conditions.
 * This method continues until the game reaches a terminal state.
 */
void Game::Run() {
  while (is_running_) {
    // Draw the current game state
    map_.Draw();
    snake_.Move();
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      is_running_ = false;
      std::cout << "Game Over! Snake collided with itself or boundary." << std::endl;
      break;
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      // Grow the snake when food is consumed
      snake_.Grow();
      // Generate new food
      food_.Generate();
    }
    
    // Update game state
    is_running_ = rules_.UpdateGameState(snake_, food_, map_);
    
    // Simple delay to control game speed (in a real implementation, this would be replaced with proper timing)
    // For now, we'll just add a small pause
    #ifdef _WIN32
      Sleep(100);  // Windows sleep in milliseconds
    #else
      usleep(100000);  // Linux sleep in microseconds
    #endif
  }
}