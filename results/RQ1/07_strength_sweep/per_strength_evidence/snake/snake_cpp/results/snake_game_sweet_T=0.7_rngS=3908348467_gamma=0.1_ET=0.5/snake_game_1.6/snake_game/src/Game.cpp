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

Game::Game()
    : snake_(std::pair<int, int>(10, 10)),
      food_(std::pair<int, int>(15, 15)),
      map_(20, 20),
      rules_() {}

void Game::Run() {
  std::cout << "Starting Snake Game...\n";
  
  // Initialize game state
  food_.Generate(map_.GetWidth(), map_.GetHeight());
  
  // Main game loop
  while (rules_.UpdateGameState(snake_, food_, map_)) {
    // Draw the current game state
    map_.Draw();
    
    // In a real implementation, this would handle input and update game state
    // For now, we'll just simulate a simple movement
    snake_.Move(Direction::UP);
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      snake_.Grow();
      food_.Consume();
      food_.Generate(map_.GetWidth(), map_.GetHeight());
    }
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      std::cout << "Game Over! Snake collided.\n";
      break;
    }
    
    // Brief pause to make the game visible
    // In a real implementation, this would be replaced with proper timing
    std::cout << "Snake size: " << snake_.GetSize() << "\n";
  }
  
  std::cout << "Game ended.\n";
}