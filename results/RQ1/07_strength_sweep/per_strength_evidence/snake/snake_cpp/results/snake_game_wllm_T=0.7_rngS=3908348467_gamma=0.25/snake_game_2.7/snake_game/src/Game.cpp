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
    : snake_(Point{10, 10}, 3),
      food_(),
      map_(20, 20),
      rules_(),
      game_over_(false) {
  // Initialize food position
  food_.Generate(Point{0, 0}, Point{map_.GetWidth() - 1, map_.GetHeight() - 1}, snake_);
}

void Game::run() {
  while (!game_over_) {
    // Move the snake
    snake_.Move();
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      game_over_ = true;
      break;
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      // Grow the snake
      snake_.Grow();
      
      // Consume the current food
      food_.Consume();
      
      // Generate new food
      food_.Generate(Point{0, 0}, Point{map_.GetWidth() - 1, map_.GetHeight() - 1}, snake_);
    }
    
    // Update game state
    rules_.UpdateGameState(snake_, food_, map_, game_over_);
    
    // Draw the game state
    map_.Draw();
    
    // Simple delay to control game speed (in a real implementation, this would be more sophisticated)
    // For now, we just print a message to indicate the game is running
    std::cout << "Game running...\n";
  }
  
  std::cout << "Game Over!\n";
}