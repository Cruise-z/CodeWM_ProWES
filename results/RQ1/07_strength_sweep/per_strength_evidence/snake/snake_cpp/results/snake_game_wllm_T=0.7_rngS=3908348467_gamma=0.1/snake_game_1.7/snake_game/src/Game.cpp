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
    : snake_(std::make_pair(10, 10)),
      food_(std::make_pair(15, 15)),
      map_(20, 20),
      rules_() {}

void Game::Run() {
  std::cout << "Starting Snake Game...\n";
  
  // Initial draw
  map_.Draw();
  std::cout << "\n";
  
  // Simple game loop for demonstration
  while (rules_.UpdateGameState(snake_, food_, map_)) {
    // In a real implementation, this would handle input, timing, etc.
    // For now, just show the state
    std::cout << "Snake size: " << snake_.GetBody().size() << "\n";
    std::cout << "Food position: (" << food_.GetPosition().first << ", " 
              << food_.GetPosition().second << ")\n";
    
    // Simple movement for demo purposes
    snake_.Move(Direction::RIGHT);
    
    // Check if food was eaten
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      snake_.Grow();
      food_.Consume();
      food_.Generate(map_.GetWidth(), map_.GetHeight());
    }
    
    // Simple delay for visualization
    #ifdef _WIN32
    Sleep(500);
    #else
    usleep(500000); // 0.5 seconds
    #endif
    
    // Clear screen (platform dependent)
    #ifdef _WIN32
    system("cls");
    #else
    system("clear");
    #endif
    
    // Redraw
    map_.Draw();
    std::cout << "\n";
  }
  
  std::cout << "Game Over! Final score: " << snake_.GetBody().size() << "\n";
}