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
    : snake_(std::make_pair(5, 5)),
      food_(std::make_pair(8, 8)),
      map_(10, 10),
      rules_() {}

void Game::Run() {
  std::cout << "Starting Snake Game...\n";
  
  // For this simplified version, we'll just run a few steps
  // In a full implementation, this would be a proper game loop
  snake_.Move(Direction::kRight);
  snake_.Move(Direction::kDown);
  
  // Check for food consumption
  if (rules_.CheckFoodConsumption(snake_, food_)) {
    snake_.Grow();
    food_.Generate(map_.GetWidth(), map_.GetHeight());
  }
  
  // Check for collisions
  if (rules_.CheckCollision(snake_, map_)) {
    std::cout << "Game Over! Snake collided.\n";
    return;
  }
  
  // Draw the current state
  map_.Draw();
  std::cout << "Snake length: " << snake_.GetLength() << "\n";
  std::cout << "Food position: (" << food_.GetPosition().first << ", " 
            << food_.GetPosition().second << ")\n";
  
  std::cout << "Game finished.\n";
}