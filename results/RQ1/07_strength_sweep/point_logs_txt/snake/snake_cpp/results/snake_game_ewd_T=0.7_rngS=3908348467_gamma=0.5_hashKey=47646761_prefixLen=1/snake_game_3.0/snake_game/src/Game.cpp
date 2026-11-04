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
      map_(),
      rules_() {
}

void Game::Run() {
  // Initialize game state
  bool game_over = false;
  int score = 0;
  
  // Generate initial food
  food_.Generate();
  
  // Main game loop
  while (!game_over) {
    // Clear screen (platform-specific)
    #ifdef _WIN32
      system("cls");
    #else
      system("clear");
    #endif
    
    // Draw game elements
    map_.Draw();
    snake_.GetPosition();  // This would typically be used for rendering
    food_.GetPosition();   // This would typically be used for rendering
    
    // Move snake
    snake_.Move(Direction::UP);  // Default movement, would be controlled by input
    
    // Check for collisions
    bool collision = rules_.CheckCollision(
        snake_.GetPosition()[0],  // Head position
        snake_.GetPosition());
    
    if (collision) {
      game_over = true;
      break;
    }
    
    // Check for food consumption
    bool consumed = rules_.CheckFoodConsumption(
        snake_.GetPosition()[0],  // Head position
        food_.GetPosition());
    
    if (consumed) {
      // Increase score
      score++;
      
      // Make snake grow
      snake_.Grow();
      
      // Generate new food
      food_.Consume();
      food_.Generate();
    }
    
    // Update game state
    rules_.UpdateGameState(
        snake_.GetPosition(),
        food_.GetPosition(),
        score,
        game_over);
    
    // Small delay to control game speed
    usleep(500000);  // 0.5 seconds
  }
  
  // Game over message
  std::cout << "Game Over! Final Score: " << score << std::endl;
}