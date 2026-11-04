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
      rules_() {
}

void Game::Run() {
  // Initialize game state
  food_.Generate();
  
  // Simple game loop - in a real implementation this would be more sophisticated
  // and handle input, timing, etc.
  while (true) {
    // Clear screen (platform dependent)
    #ifdef _WIN32
      system("cls");
    #else
      system("clear");
    #endif
    
    // Draw the game state
    map_.Draw();
    snake_.GetSegments(); // This might be used for drawing
    food_.GetPosition();  // This might be used for drawing
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      std::cout << "Game Over! Snake collided with boundary or itself." << std::endl;
      break;
    }
    
    // Check if food was consumed
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      snake_.Grow();
      food_.Generate();
    }
    
    // Move the snake
    // In a real game, this would be driven by input
    snake_.Move(Direction::kRight); // Default movement for demo
    
    // Small delay for visualization
    // In a real implementation, this would be replaced with proper timing
    #ifdef _WIN32
      Sleep(500); // Windows sleep in milliseconds
    #else
      usleep(500000); // Linux sleep in microseconds
    #endif
  }
}