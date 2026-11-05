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
    : snake_(Point{10, 10}),  // Initialize snake at center of map
      food_(),
      map_(20, 20),           // Create a 20x20 game map
      rules_() {
  // Generate initial food position
  food_.Generate(map_.GetWidth(), map_.GetHeight(), snake_.GetSegments());
}

void Game::Run() {
  std::cout << "Starting Snake Game...\n";
  
  while (rules_.UpdateGameState(snake_, food_, map_)) {
    // Clear screen (platform dependent)
    #ifdef _WIN32
        system("cls");
    #else
        system("clear");
    #endif
    
    // Draw the game elements
    map_.Draw();
    snake_.Move();
    
    // Check if food was consumed
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      snake_.Grow();
      food_.Consume();
      food_.Generate(map_.GetWidth(), map_.GetHeight(), snake_.GetSegments());
    }
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      std::cout << "Game Over! Snake collided.\n";
      break;
    }
    
    // Brief pause to control game speed
    usleep(500000);  // 0.5 seconds
  }
}