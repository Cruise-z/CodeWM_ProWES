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
 * Initializes the game components with default settings.
 */
Game::Game()
    : snake_(Point{10, 10}),  // Start snake in the middle of the map
      food_(map_),             // Initialize food on the map
      game_over_(false) {
}

/**
 * @brief Runs the main game loop.
 * 
 * This method orchestrates the game flow by updating the snake position,
 * checking for collisions, handling food consumption, and drawing the game
 * state. The loop continues until a game over condition is met.
 */
void Game::Run() {
  // Main game loop
  while (!game_over_) {
    // Clear screen (platform-specific)
    #ifdef _WIN32
      system("cls");
    #else
      system("clear");
    #endif
    
    // Draw the current game state
    map_.Draw();
    
    // Move the snake (in a real implementation, this would be based on input)
    // For now, we'll just move it right
    snake_.Move(Direction::RIGHT);
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      game_over_ = true;
      break;
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      // Grow the snake
      snake_.Grow();
      
      // Generate new food
      food_.Generate(map_);
    }
    
    // Update game state
    rules_.UpdateGameState(snake_, food_, map_, game_over_);
    
    // Small delay to control game speed
    std::this_thread::sleep_for(std::chrono::milliseconds(500));
  }
  
  // Display game over message
  std::cout << "Game Over!" << std::endl;
}