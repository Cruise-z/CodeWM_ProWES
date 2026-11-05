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
    : snake_(Point{10, 10}),  // Start snake in the middle of the map
      food_(),
      map_(20, 20),           // Default 20x20 map
      rules_(map_) {
  // Initialize food at a random position
  food_.Generate(map_);
}

void Game::Run() {
  bool game_over = false;
  int32_t score = 0;
  
  std::cout << "Welcome to Snake Game!" << std::endl;
  std::cout << "Use WASD keys to control the snake." << std::endl;
  std::cout << "Press any key to start..." << std::endl;
  std::cin.get();  // Wait for user input
  
  while (!game_over) {
    // Clear screen (platform-specific)
    #ifdef _WIN32
      system("cls");
    #else
      system("clear");
    #endif
    
    // Draw the game state
    map_.Draw();
    snake_.Move();
    
    // Check for collisions
    if (rules_.CheckCollision(snake_)) {
      game_over = true;
      break;
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      snake_.Grow();
      food_.Consume();
      score += 10;
      
      // Generate new food
      food_.Generate(map_);
    }
    
    // Update game state
    rules_.UpdateGameState(snake_, food_, game_over, score);
    
    // Display score
    std::cout << "Score: " << score << std::endl;
    
    // Small delay for game speed
    std::this_thread::sleep_for(std::chrono::milliseconds(500));
  }
  
  std::cout << "Game Over! Final Score: " << score << std::endl;
}