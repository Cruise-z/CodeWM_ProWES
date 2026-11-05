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
      map_(20, 20),
      rules_(),
      game_over_(false) {
  // Initialize food position
  food_.Generate(snake_.GetPosition(), snake_.GetBody());
}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the game loop which includes updating game state, checking
 * for collisions, handling food consumption, and rendering the game.
 * The loop continues until the game ends.
 */
void Game::Run() {
  // Initial draw
  map_.Draw();
  std::cout << "Welcome to Snake Game! Use WASD to control the snake." << std::endl;
  
  while (!game_over_) {
    // Process input (simplified for this example)
    // In a real implementation, you would handle actual keyboard input
    
    // Move the snake
    snake_.Move();
    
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
      food_.Generate(snake_.GetPosition(), snake_.GetBody());
    }
    
    // Update game state
    rules_.UpdateGameState(snake_, food_, map_, game_over_);
    
    // Draw the updated game state
    map_.Draw();
    
    // Small delay to control game speed
    std::this_thread::sleep_for(std::chrono::milliseconds(500));
  }
  
  // Game over message
  std::cout << "Game Over!" << std::endl;
}