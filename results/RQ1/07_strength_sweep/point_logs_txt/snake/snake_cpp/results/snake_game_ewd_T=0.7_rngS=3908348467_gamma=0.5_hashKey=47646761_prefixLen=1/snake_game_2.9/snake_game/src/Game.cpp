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
    : snake_(), food_(), map_(), rules_() {}

void Game::Run() {
  // Simple game loop for demonstration
  // In a real implementation, this would likely be more complex
  // and handle input, timing, rendering, etc.
  
  // Initialize game state
  food_.Generate();
  
  // For demo purposes, we'll just show the initial state
  map_.Draw();
  std::cout << "Snake position: ";
  auto snake_pos = snake_.GetPosition();
  for (const auto& pos : snake_pos) {
    std::cout << "(" << pos.first << "," << pos.second << ") ";
  }
  std::cout << std::endl;
  
  std::cout << "Food position: (" << food_.GetPosition().first 
            << "," << food_.GetPosition().second << ")" << std::endl;
  
  // Basic game loop iteration
  // In a real implementation, this would continue until game over
  std::cout << "Game running... (demo mode)" << std::endl;
}