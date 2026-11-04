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
    : snake_(std::make_pair(5, 5)),
      food_(std::make_pair(8, 8)),
      map_(10, 10),
      rules_(),
      is_running_(true) {}

/**
 * @brief Runs the main game loop.
 * 
 * This method orchestrates the game execution, including
 * updating game state, handling user input, and rendering
 * the game screen.
 */
void Game::Run() {
  while (is_running_) {
    // Draw the current state of the map
    map_.Draw();
    
    // Move the snake
    snake_.Move();
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      is_running_ = false;
      break;
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      // Grow the snake
      snake_.Grow();
      
      // Generate new food
      food_.Generate(map_.GetWidth(), map_.GetHeight());
    }
    
    // Update game state
    is_running_ = rules_.UpdateGameState(&snake_, &food_, map_);
    
    // Small delay to control game speed (in a real implementation,
    // this would likely be replaced with proper timing mechanisms)
    // For now, we'll just add a simple pause
    #ifdef _WIN32
      Sleep(100);  // Windows sleep
    #else
      usleep(100000);  // Linux/Mac sleep (100ms)
    #endif
  }
  
  std::cout << "Game Over!" << std::endl;
}