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
    : snake_(Point{10, 10}),  // Start snake at center of map
      food_(map_),
      map_(20, 20),           // Default map size
      rules_(),
      game_over_(false) {
  // Generate initial food
  food_.Generate(snake_);
}

/**
 * @brief Runs the main game loop.
 * 
 * This method orchestrates the game execution by repeatedly calling the
 * necessary update methods for snake movement, food generation, collision
 * detection, and game state updates until the game ends.
 */
void Game::Run() {
  std::cout << "Starting Snake Game..." << std::endl;
  std::cout << "Use WASD keys to control the snake. Press 'q' to quit." << std::endl;
  
  // Main game loop
  while (!game_over_) {
    // Clear screen (simple approach)
    std::cout << "\033[2J\033[H";
    
    // Draw the current state of the game
    map_.Draw();
    
    // Display game info
    std::cout << "Score: " << snake_.GetSegments().size() - 1 << std::endl;
    
    // Process input (simplified - in a real implementation, you'd want proper input handling)
    // For now, just simulate movement
    snake_.Move(Direction::RIGHT);
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      snake_.Grow();
      food_.Consume();
      food_.Generate(snake_);
    }
    
    // Update game state (check collisions)
    rules_.UpdateGameState(snake_, food_, map_, game_over_);
    
    // Small delay to control game speed
    std::this_thread::sleep_for(std::chrono::milliseconds(500));
  }
  
  // Game over message
  std::cout << "\033[2J\033[H";
  std::cout << "Game Over! Final Score: " << snake_.GetSegments().size() - 1 << std::endl;
}