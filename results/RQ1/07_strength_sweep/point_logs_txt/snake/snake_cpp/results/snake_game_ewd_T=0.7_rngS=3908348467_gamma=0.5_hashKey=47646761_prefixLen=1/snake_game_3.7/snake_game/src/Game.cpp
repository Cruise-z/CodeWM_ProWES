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
      map_(10, 10),
      rules_() {
}

void Game::Run() {
  bool game_over = false;
  int score = 0;
  
  // Generate initial food
  food_.Generate(map_.GetWidth(), map_.GetHeight());
  
  while (!game_over) {
    // Clear screen (placeholder)
    std::cout << "\033[2J\033[1;1H";  // ANSI escape codes to clear screen and move cursor
    
    // Draw the game map
    map_.Draw();
    
    // Display score
    std::cout << "Score: " << score << std::endl;
    
    // Move the snake
    snake_.Move(Direction::UP);  // Placeholder direction
    
    // Check for collisions
    if (rules_.CheckCollision(snake_.GetPosition(), 
                              map_.GetWidth(), 
                              map_.GetHeight())) {
      game_over = true;
      break;
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_.GetPosition(), 
                                    food_.GetPosition())) {
      // Grow the snake
      snake_.Grow();
      
      // Generate new food
      food_.Generate(map_.GetWidth(), map_.GetHeight());
      
      // Increase score
      score += 10;
    }
    
    // Update game state
    rules_.UpdateGameState(snake_.GetPosition(), 
                           food_.GetPosition(), 
                           map_.GetWidth(), 
                           map_.GetHeight(), 
                           score, 
                           game_over);
    
    // Small delay to control game speed (placeholder)
    usleep(500000);  // 0.5 second delay
  }
  
  // Game over message
  std::cout << "Game Over! Final Score: " << score << std::endl;
}