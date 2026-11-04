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
    : snake_(Point{10, 10}),  // Initialize snake at center of default map
      food_(Point{15, 15}),   // Initialize food at a different position
      map_(20, 20),           // Default map size
      rules_() {}             // Initialize rules

void Game::Run() {
  std::cout << "Starting Snake Game..." << std::endl;
  map_.Draw();
  
  // Simple game loop for demonstration
  while (rules_.UpdateGameState(snake_, food_, map_)) {
    // In a real implementation, this would handle input, update, render cycle
    // For now, we just show the current state
    std::cout << "Snake length: " << snake_.GetLength() << std::endl;
    std::cout << "Food consumed: " << (food_.IsConsumed() ? "Yes" : "No") << std::endl;
    
    // Simple movement for demo purposes
    snake_.Move(Direction::UP);
    
    // Check if food should be regenerated
    if (food_.IsConsumed()) {
      food_.Generate(snake_, map_);
    }
    
    // Break after a few iterations for demo
    static int iterations = 0;
    if (++iterations > 10) break;
  }
  
  std::cout << "Game Over!" << std::endl;
}