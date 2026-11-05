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

void Game::run() {
  // Initialize game state
  food_.Generate({10, 10});
  
  // Simple game loop
  for (int i = 0; i < 10; ++i) {
    // Move snake
    snake_.Move(Direction::RIGHT);
    
    // Check for collisions
    Position head_pos = snake_.GetHeadPosition();
    if (rules_.CheckCollision(head_pos, map_)) {
      std::cout << "Game over! Collision detected." << std::endl;
      break;
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      snake_.Grow();
      food_.Generate({5, 5});  // Generate new food
    }
    
    // Draw current state
    map_.Draw();
    std::cout << "Snake position: (" << head_pos.x << ", " << head_pos.y << ")" << std::endl;
    
    // Small delay for visualization (in a real game this would be replaced with proper timing)
    // For now, we just show the state changes
  }
}