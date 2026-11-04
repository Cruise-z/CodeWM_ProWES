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
      map_(20, 20),
      rules_(map_) {
  // Initialize the snake at the center of the map
  snake_.SetPosition({map_.GetWidth() / 2, map_.GetHeight() / 2});
  
  // Generate initial food
  food_.Generate(map_);
}

void Game::Run() {
  const int kGameSpeedMs = 500;  // Game speed in milliseconds
  
  std::cout << "Welcome to Snake Game!\n";
  std::cout << "Use WASD keys to control the snake.\n";
  std::cout << "Press 'q' to quit.\n";
  
  while (true) {
    // Clear screen (platform-specific)
    #ifdef _WIN32
      system("cls");
    #else
      system("clear");
    #endif
    
    // Draw the game state
    map_.Draw();
    snake_.Draw();  // Assuming Snake has a Draw method
    food_.Draw();   // Assuming Food has a Draw method
    
    // Check for collisions
    if (rules_.CheckCollision(snake_)) {
      std::cout << "Game Over! Snake collided.\n";
      break;
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      snake_.Grow();
      food_.Generate(map_);
    }
    
    // Move the snake
    snake_.Move(Direction::kRight);  // Default movement, in a real game this would be controlled by input
    
    // Small delay to control game speed
    std::this_thread::sleep_for(std::chrono::milliseconds(kGameSpeedMs));
  }
}