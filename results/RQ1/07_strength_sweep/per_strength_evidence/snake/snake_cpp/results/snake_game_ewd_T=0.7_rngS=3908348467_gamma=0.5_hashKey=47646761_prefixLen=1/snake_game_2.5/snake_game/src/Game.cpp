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
    : snake_({{5, 5}}),   // Start snake at center of default map
      food_({0, 0}),      // Initialize food at (0,0)
      map_(20, 20),       // Default map size 20x20
      rules_() {}         // Default rules initialization

void Game::Run() {
  // Generate initial food position
  food_.Generate(map_);
  
  // Simple game loop for demonstration
  // In a real implementation, this would likely be more complex
  // and handle input, timing, rendering, etc.
  for (int i = 0; i < 10; ++i) {
    // Move snake (in a real implementation, this would come from input)
    snake_.Move(Direction::kRight);
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      std::cout << "Game Over! Snake collided.\n";
      break;
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      // Consume food
      food_.Consume();
      
      // Grow snake
      snake_.Grow();
      
      // Generate new food
      food_.Generate(map_);
    }
    
    // Update game state
    rules_.UpdateGameState(&snake_, &food_, map_);
    
    // Draw the current state (in a real implementation, this would render)
    map_.Draw();
    
    // Print snake position for debugging
    std::cout << "Snake body size: " << snake_.GetBody().size() << "\n";
  }
}