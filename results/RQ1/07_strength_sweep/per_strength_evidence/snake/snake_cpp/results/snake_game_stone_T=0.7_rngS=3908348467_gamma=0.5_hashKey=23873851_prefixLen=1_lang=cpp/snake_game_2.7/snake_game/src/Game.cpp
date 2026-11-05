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

Game::Game()
    : snake_(Position{10, 10}),
      food_(Position{15, 15}),
      map_(20, 20),
      rules_(),
      game_over_(false) {
  // Initialize the game with default values
  // Snake starts at position (10, 10)
  // Food starts at position (15, 15)
  // Map is 20x20
}

void Game::Run() {
  // Main game loop
  while (!game_over_) {
    // Draw the current state of the game
    map_.Draw(snake_, food_);
    
    // Process user input (in a real implementation, this would read actual input)
    // For now, we'll simulate movement
    snake_.Move(Direction::kRight);
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      game_over_ = true;
      break;
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      snake_.Grow();
      food_.Consume();
      food_.Generate(map_);
    }
    
    // Update game state
    rules_.UpdateGameState(game_over_, snake_, map_, food_);
    
    // Small delay to control game speed
    std::this_thread::sleep_for(std::chrono::milliseconds(500));
  }
  
  // Display game over message
  std::cout << "Game Over!" << std::endl;
}