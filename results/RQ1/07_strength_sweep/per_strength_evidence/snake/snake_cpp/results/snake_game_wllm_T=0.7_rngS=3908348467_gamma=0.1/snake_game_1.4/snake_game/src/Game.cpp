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
    : snake_(std::make_pair(10, 10)),
      food_(std::make_pair(15, 15)),
      map_(20, 20),
      rules_() {}

void Game::Run() {
  std::cout << "Starting Snake Game...\n";
  int score = 0;
  bool game_running = true;

  while (game_running) {
    // Draw the current state of the game
    map_.Draw();
    snake_.GetPositions(); // This would typically be used for drawing
    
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
      food_.Generate(map_.GetWidth() - 1, map_.GetHeight() - 1);
      
      // Increase score
      score++;
      std::cout << "Food consumed! Score: " << score << "\n";
    }

    // Move the snake
    snake_.Move(Direction::UP); // Default movement for demo purposes
    
    // Update game state
    game_running = rules_.UpdateGameState(snake_, food_, map_, score);
    
    // Simple delay to slow down the game for demonstration
    // In a real implementation, this would be replaced with proper timing
    for (volatile int i = 0; i < 1000000; ++i) {}
  }
}