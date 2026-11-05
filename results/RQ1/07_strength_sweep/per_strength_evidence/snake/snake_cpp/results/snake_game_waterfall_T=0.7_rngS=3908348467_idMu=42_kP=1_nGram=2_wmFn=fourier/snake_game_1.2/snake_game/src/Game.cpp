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
      map_(),
      rules_(map_) {
  // Initialize food at a random position
  food_.Generate(map_.GetWidth(), map_.GetHeight());
}

void Game::Run() {
  // Simple game loop for demonstration purposes
  // In a real implementation, this would contain the main game loop
  // with input handling, rendering, and update logic
  
  // Draw initial state
  map_.Draw();
  std::cout << "Snake length: " << snake_.GetLength() << std::endl;
  std::cout << "Food position: (" << food_.GetPosition()[0] << ", " 
            << food_.GetPosition()[1] << ")" << std::endl;
  
  // For now, just demonstrate the basic functionality
  // In a full implementation, this would be a proper game loop
  // with continuous updates and rendering
}