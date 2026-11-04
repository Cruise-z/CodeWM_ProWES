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
    : snake_(),
      food_(),
      map_(20, 20),  // Default map size
      rules_() {
  // Initialize food position
  food_.Generate(snake_, map_.GetWidth(), map_.GetHeight());
}

void Game::Run() {
  int score = 0;
  const int kDelayMs = 500;  // Game speed delay
  
  std::cout << "Welcome to Snake Game!\n";
  std::cout << "Use WASD keys to control the snake.\n";
  std::cout << "Press 'q' to quit.\n\n";
  
  while (true) {
    // Clear screen (simple approach)
    std::cout << "\033[2J\033[1;1H";
    
    // Draw the game state
    std::cout << map_.Draw() << "\n";
    std::cout << "Score: " << score << "\n";
    
    // Move snake
    snake_.Move(Direction::kRight);  // Default movement, will be replaced by input
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      std::cout << "Game Over! Final Score: " << score << "\n";
      break;
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      snake_.Grow();
      food_.Generate(snake_, map_.GetWidth(), map_.GetHeight());
      score += 10;
    }
    
    // Update game state
    if (!rules_.UpdateGameState(snake_, food_, map_, score)) {
      std::cout << "Game Over! Final Score: " << score << "\n";
      break;
    }
    
    // Small delay to control game speed
    std::this_thread::sleep_for(std::chrono::milliseconds(kDelayMs));
  }
}