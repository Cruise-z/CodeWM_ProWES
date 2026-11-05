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
      rules_() {
}

/**
 * @brief Runs the main game loop.
 * 
 * This method contains the primary game loop that handles input, updates
 * game state, and renders the game display until the game ends.
 */
void Game::Run() {
  // Generate initial food
  food_.Generate();
  
  // Main game loop
  while (rules_.GetGameState() == Rules::GameState::kPlaying) {
    // Clear screen (platform-specific)
    #ifdef _WIN32
        system("cls");
    #else
        system("clear");
    #endif
    
    // Draw the game map
    map_.Draw();
    
    // Draw the snake
    // Note: In a real implementation, this would involve rendering the snake
    // on the map display, which is omitted here for simplicity.
    
    // Draw the food
    // Note: In a real implementation, this would involve rendering the food
    // on the map display, which is omitted here for simplicity.
    
    // Process input (simplified - in a real game this would handle user input)
    // For now, we'll just move the snake automatically
    
    // Move the snake
    snake_.Move();
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      rules_.UpdateGameState(snake_, food_, map_);
      break;
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      snake_.Grow();
      food_.Consume();
      food_.Generate();
    }
    
    // Update game state
    rules_.UpdateGameState(snake_, food_, map_);
    
    // Small delay to control game speed
    std::this_thread::sleep_for(std::chrono::milliseconds(500));
  }
  
  // Game over message
  std::cout << "Game Over!" << std::endl;
}