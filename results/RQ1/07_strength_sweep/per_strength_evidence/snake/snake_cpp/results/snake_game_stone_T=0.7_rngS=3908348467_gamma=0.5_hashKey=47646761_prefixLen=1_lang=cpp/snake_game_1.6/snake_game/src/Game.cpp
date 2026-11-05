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
    : snake_(),
      food_(),
      map_(20, 20),  // Default map size
      rules_(map_) {
  // Initialize game components
  food_.Generate(map_);
}

void Game::Run() {
  // Simple game loop for demonstration
  // In a real implementation, this would handle input, update, render cycle
  std::cout << "Starting game..." << std::endl;
  
  // Draw initial state
  map_.Draw();
  
  // For demo purposes, just show the initial state
  std::cout << "Initial snake length: " << snake_.GetLength() << std::endl;
  std::cout << "Food position: (" << food_.GetPosition().x << ", " 
            << food_.GetPosition().y << ")" << std::endl;
  
  // In a full implementation, we would have a proper game loop here
  // that processes input, updates game state, and renders the screen
}