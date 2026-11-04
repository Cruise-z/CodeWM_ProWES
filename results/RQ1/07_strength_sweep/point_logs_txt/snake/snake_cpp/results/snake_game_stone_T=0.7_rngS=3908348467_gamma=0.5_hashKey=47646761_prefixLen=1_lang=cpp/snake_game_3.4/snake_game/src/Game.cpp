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
    : snake_(), food_(), map_(), rules_() {
  // Constructor initializes all game components
}

void Game::Run() {
  // Generate initial food
  food_.Generate();
  
  // Main game loop
  while (true) {
    // Draw the current state
    map_.Draw();
    snake_.GetPosition();  // This might trigger drawing in a real implementation
    
    // Move the snake
    snake_.Move(Direction::UP);  // Default movement, would be controlled by input in a real game
    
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
      food_.Generate();
      
      // Increase score
      // Note: Score handling is managed internally by Rules class
    }
    
    // Update game state
    if (!rules_.UpdateGameState(&snake_, &food_, map_)) {
      std::cout << "Game Over!\n";
      break;
    }
    
    // Small delay to control game speed (in a real implementation)
    // std::this_thread::sleep_for(std::chrono::milliseconds(500));
  }
}