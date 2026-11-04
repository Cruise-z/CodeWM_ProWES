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
      map_(20, 20),
      rules_() {
  // Initialize food at a random position
  food_.Generate(map_);
}

void Game::Run() {
  std::cout << "Starting Snake Game...\n";
  
  // Main game loop
  while (true) {
    // Clear screen (platform dependent)
    #ifdef _WIN32
        system("cls");
    #else
        system("clear");
    #endif
    
    // Draw the game state
    map_.Draw();
    snake_.GetBody(); // Access body to show current state
    food_.GetPosition(); // Access food position to show current state
    
    // Process input (simplified for this example)
    // In a real implementation, this would read keyboard input
    
    // Move the snake
    snake_.Move(Direction::kRight); // Default movement for demo
    
    // Check game state
    GameOutcome outcome = rules_.UpdateGameState(snake_, food_, map_);
    
    // Check if game should continue
    if (outcome == GameOutcome::kGameOver) {
      std::cout << "Game Over! Final score: " << snake_.GetBody().size() << "\n";
      break;
    }
    
    // Generate new food if needed (simplified)
    if (food_.IsConsumed()) {
      food_.Generate(map_);
    }
    
    // Small delay for visibility (platform dependent)
    #ifdef _WIN32
        Sleep(500); // Windows sleep in milliseconds
    #else
        usleep(500000); // Linux sleep in microseconds
    #endif
  }
}