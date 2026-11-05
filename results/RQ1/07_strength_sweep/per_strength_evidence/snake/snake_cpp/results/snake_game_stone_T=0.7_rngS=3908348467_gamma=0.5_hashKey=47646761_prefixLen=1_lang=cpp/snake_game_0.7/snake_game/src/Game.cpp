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
    : snake_(Point(5, 5)),
      food_(10, 10),
      map_(10, 10),
      rules_(map_) {
  // Initialize game components with default values
  // Snake starts at center of map
  // Food is generated at random position
  // Map is 10x10
  // Rules engine uses the map
}

void Game::Run() {
  uint32_t score = 0;
  bool game_running = true;
  
  // Generate initial food
  food_.Generate(snake_);
  
  while (game_running) {
    // Clear screen (platform-specific)
    #ifdef _WIN32
      system("cls");
    #else
      system("clear");
    #endif
    
    // Draw game elements
    map_.Draw();
    snake_.Draw();
    food_.Draw();
    
    // Display score
    std::cout << "Score: " << score << std::endl;
    
    // Process input (simplified for this example)
    // In a real implementation, you would handle actual input
    // For now, we'll just move the snake in a fixed pattern
    
    // Move snake
    snake_.Move(Direction::UP);
    
    // Check game rules
    game_running = rules_.UpdateGameState(snake_, food_, score);
    
    // Check if food was consumed
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      snake_.Grow();
      food_.Consume();
      food_.Generate(snake_);
    }
    
    // Simple delay to control game speed
    // In a real implementation, you'd use proper timing
    for (volatile int i = 0; i < 100000000; ++i) {}
  }
  
  std::cout << "Game Over! Final Score: " << score << std::endl;
}