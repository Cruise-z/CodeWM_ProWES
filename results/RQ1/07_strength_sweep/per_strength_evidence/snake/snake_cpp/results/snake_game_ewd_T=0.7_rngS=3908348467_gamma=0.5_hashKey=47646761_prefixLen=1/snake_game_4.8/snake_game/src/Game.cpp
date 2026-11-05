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
      map_(10, 10),
      rules_() {
}

void Game::Run() {
  // Initialize game state
  bool game_over = false;
  int score = 0;
  bool food_consumed = false;
  
  // Generate initial food
  food_.Generate(map_.GetWidth(), map_.GetHeight());
  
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
    snake_.Draw();
    food_.Draw();
    
    // Display score
    std::cout << "Score: " << score << std::endl;
    
    // Move snake
    snake_.Move(Direction::UP);  // For demo purposes, always move up
    
    // Check for collisions
    const auto& snake_positions = snake_.GetPosition();
    if (rules_.CheckCollision(snake_positions, map_.GetWidth(), map_.GetHeight())) {
      game_over = true;
      break;
    }
    
    // Check for food consumption
    const auto& food_position = food_.GetPosition();
    if (rules_.CheckFoodConsumption(snake_positions, food_position)) {
      snake_.Grow();
      food_.Consume();
      score += 10;
      food_consumed = true;
    }
    
    // Generate new food if consumed
    if (food_consumed) {
      food_.Generate(map_.GetWidth(), map_.GetHeight());
      food_consumed = false;
    }
    
    // Small delay for visibility
    std::this_thread::sleep_for(std::chrono::milliseconds(500));
  }
  
  // Game over message
  std::cout << "Game Over! Final Score: " << score << std::endl;
}