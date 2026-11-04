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
      map_(),
      rules_() {
  // Initialize game components
  food_.Generate();
}

void Game::Run() {
  const int kFrameDelayMs = 500;  // Delay between frames in milliseconds
  
  std::cout << "Starting Snake Game...\n";
  
  while (true) {
    // Clear screen (platform-specific)
    #ifdef _WIN32
      system("cls");
    #else
      system("clear");
    #endif
    
    // Update game state
    rules_.UpdateGameState(snake_, food_, map_);
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      std::cout << "Game Over! Snake collided with itself or boundaries.\n";
      break;
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      snake_.Grow();
      food_.Consume();
      food_.Generate();
    }
    
    // Draw the game
    map_.Draw();
    snake_.Draw();  // Note: This method needs to be implemented in Snake class
    
    // Wait for next frame
    std::this_thread::sleep_for(std::chrono::milliseconds(kFrameDelayMs));
    
    // For demonstration purposes, let's add a simple way to quit
    // In a real implementation, this would be handled by input events
    static int frame_count = 0;
    if (++frame_count > 100) {  // Auto-quit after 100 frames for demo
      std::cout << "Game ended after 100 frames.\n";
      break;
    }
  }
}