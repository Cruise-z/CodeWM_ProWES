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
    : snake_({{10, 10}}),  // Start snake in the middle of the map
      food_(Point{15, 15}),  // Start food at a fixed location
      map_(20, 20),          // Create a 20x20 map
      rules_() {
  // Initialize the game components
  food_.Generate(map_);
}

void Game::Run() {
  std::cout << "Starting Snake Game...\n";
  
  // Simple game loop for demonstration
  // In a real implementation, this would handle input, timing, and rendering
  for (int i = 0; i < 10; ++i) {
    // Move the snake
    snake_.Move(Direction::kRight);
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      std::cout << "Game Over! Snake collided.\n";
      break;
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      // Grow the snake
      snake_.Grow();
      
      // Generate new food
      food_.Generate(map_);
      
      std::cout << "Food eaten! Snake grew.\n";
    }
    
    // Update game state
    rules_.UpdateGameState(&snake_, &food_, map_);
    
    // Draw the map
    map_.Draw();
    
    // Brief pause to visualize the game
    std::this_thread::sleep_for(std::chrono::milliseconds(500));
  }
  
  std::cout << "Game finished.\n";
}