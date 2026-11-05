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
      food_(Point{15, 15}),   // Initialize food at some other position
      map_(20, 20),           // Default map size
      rules_() {}             // Initialize rules

void Game::Run() {
  // Draw initial state
  map_.Draw();
  std::cout << "Snake length: " << snake_.GetLength() << std::endl;
  
  // Simple game loop - in a real implementation, this would be more complex
  // and handle input, timing, etc.
  while (rules_.UpdateGameState(snake_, food_, map_)) {
    // In a real game, we would:
    // 1. Handle user input for direction
    // 2. Update snake position
    // 3. Check for collisions
    // 4. Check for food consumption
    // 5. Generate new food if needed
    // 6. Redraw the game state
    
    // For this minimal implementation, we just show the current state
    map_.Draw();
    std::cout << "Snake length: " << snake_.GetLength() << std::endl;
    
    // Break after a few iterations for demo purposes
    break;
  }
}