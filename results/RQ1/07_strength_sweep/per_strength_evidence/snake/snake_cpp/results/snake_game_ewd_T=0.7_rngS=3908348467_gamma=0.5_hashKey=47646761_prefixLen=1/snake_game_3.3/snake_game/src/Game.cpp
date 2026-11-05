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
  // Initialize game state
  food_.Generate();
  
  // Simple game loop
  while (true) {
    // Move snake
    snake_.Move(Direction::UP);  // For demo purposes, always move up
    
    // Check for collisions
    if (rules_.CheckCollision(snake_.GetPosition(), 
                              map_.GetWidth(), 
                              map_.GetHeight())) {
      std::cout << "Game Over! Snake collided." << std::endl;
      break;
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(
            snake_.GetPosition().front(), 
            food_.GetPosition())) {
      // Grow snake
      snake_.Grow();
      
      // Generate new food
      food_.Consume();
      food_.Generate();
    }
    
    // Update game state
    if (!rules_.UpdateGameState(
            const_cast<std::vector<std::pair<int, int>>&>(snake_.GetPosition()),
            const_cast<std::pair<int, int>&>(food_.GetPosition()),
            map_.GetWidth(),
            map_.GetHeight())) {
      std::cout << "Game Over!" << std::endl;
      break;
    }
    
    // Draw game state
    map_.Draw();
    
    // Small delay for visualization (in a real game this would be handled differently)
    // For now, just break after one iteration to avoid infinite loop in this simple demo
    break;
  }
}