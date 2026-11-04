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

Game::Game() : snake_({5, 5}), food_(), map_(10, 10), rules_() {
  // Initialize food at a random position
  food_.Generate(map_.GetWidth() - 1, map_.GetHeight() - 1);
}

void Game::Run() {
  // Simple game loop for demonstration purposes
  std::cout << "Starting Snake Game...\n";
  
  // Draw initial state
  map_.Draw();
  std::cout << "Snake length: " << snake_.GetLength() << "\n";
  std::cout << "Food position: (" << food_.GetPosition().first 
            << ", " << food_.GetPosition().second << ")\n";
  
  // Basic game logic simulation
  // Move snake
  snake_.Move(0, 1);  // Move down
  
  // Check for food consumption
  if (rules_.CheckFoodConsumption(snake_, food_)) {
    snake_.Grow();
    food_.Consume();
    food_.Generate(map_.GetWidth() - 1, map_.GetHeight() - 1);
    std::cout << "Food consumed! Snake grew.\n";
  }
  
  // Check for collisions
  if (rules_.CheckCollision(snake_, map_)) {
    std::cout << "Game Over: Collision detected!\n";
    return;
  }
  
  // Draw updated state
  std::cout << "Updated state:\n";
  map_.Draw();
  std::cout << "Snake length: " << snake_.GetLength() << "\n";
}