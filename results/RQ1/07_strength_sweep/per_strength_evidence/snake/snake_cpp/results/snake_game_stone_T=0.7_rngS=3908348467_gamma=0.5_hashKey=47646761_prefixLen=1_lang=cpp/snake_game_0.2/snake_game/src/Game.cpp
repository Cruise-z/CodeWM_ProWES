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
    : snake_(),
      food_(),
      map_(20, 20),  // Default map size 20x20
      rules_(map_) {}

void Game::Run() {
  // Initialize game state
  snake_.SetPosition({10, 10});  // Start snake in the middle
  food_.Generate(map_);
  
  std::cout << "Starting Snake Game...\n";
  map_.Draw();
  
  // Main game loop
  while (true) {
    // Move snake
    snake_.Move(Direction::kRight);  // Simple movement for demo
    
    // Check for collisions
    if (rules_.CheckCollision(snake_)) {
      std::cout << "Game Over! Snake collided.\n";
      break;
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      snake_.Grow();
      food_.Consume();
      food_.Generate(map_);
    }
    
    // Update game state
    if (!rules_.UpdateGameState(snake_, food_)) {
      std::cout << "Game Over!\n";
      break;
    }
    
    // Draw updated game state
    map_.Draw();
    
    // Simple delay to visualize game
    // In a real implementation, you might use sleep or a game loop timer
    break;  // For simplicity in this demo, just run once
  }
}