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
    : snake_(), food_(), map_(), rules_() {}

void Game::Run() {
  // Main game loop
  while (rules_.UpdateGameState(&snake_, &food_, map_)) {
    // Draw the game state
    map_.Draw();
    
    // Move the snake
    snake_.Move(Direction::RIGHT);  // Default movement, in a real game this would be controlled by input
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      break;  // Game over on collision
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      snake_.Grow();  // Grow the snake when food is eaten
      food_.Generate();  // Generate new food
    }
    
    // In a real implementation, we would add a delay here to control game speed
    // std::this_thread::sleep_for(std::chrono::milliseconds(100));
  }
  
  std::cout << "Game Over!" << std::endl;
}