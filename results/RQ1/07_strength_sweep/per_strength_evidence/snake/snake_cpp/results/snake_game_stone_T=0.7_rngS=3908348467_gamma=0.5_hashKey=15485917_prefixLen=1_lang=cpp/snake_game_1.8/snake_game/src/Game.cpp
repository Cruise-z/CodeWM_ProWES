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
      food_(Point(3, 3)),
      map_(10, 10),
      rules_() {}

void Game::Run() {
  std::cout << "Starting Snake Game...\n";
  
  // Initialize food position
  food_.Generate(snake_, Point(map_.GetWidth(), map_.GetHeight()));
  
  // Main game loop
  while (true) {
    // Draw the current state
    map_.Draw();
    snake_.Move();
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      std::cout << "Game Over! Snake collided with wall or itself.\n";
      break;
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      snake_.Grow();
      food_.Generate(snake_, Point(map_.GetWidth(), map_.GetHeight()));
    }
    
    // Update game state
    if (!rules_.UpdateGameState(snake_, food_, map_)) {
      std::cout << "Game Over!\n";
      break;
    }
    
    // Small delay to make the game visible
    // In a real implementation, this would be replaced with proper timing
    // For now, we'll just pause briefly
    #ifdef _WIN32
        Sleep(100);  // Windows sleep
    #else
        usleep(100000);  // Unix sleep (microseconds)
    #endif
    
    // Clear screen (platform-specific)
    #ifdef _WIN32
        system("cls");  // Windows clear
    #else
        system("clear");  // Unix clear
    #endif
  }
}