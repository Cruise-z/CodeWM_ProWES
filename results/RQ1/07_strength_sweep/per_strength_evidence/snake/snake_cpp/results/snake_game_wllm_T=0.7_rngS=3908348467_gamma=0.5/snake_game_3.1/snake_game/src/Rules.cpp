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

#include "Rules.h"

Rules::Rules() {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  Position head = snake.GetHeadPosition();
  
  // Check if head position is outside map boundaries
  if (!map.IsValidPosition(head)) {
    return true;
  }
  
  // Check if snake collides with itself
  // Compare head position with all body segments except the head itself
  auto body_positions = snake.GetBodyPositions();
  for (size_t i = 1; i < body_positions.size(); ++i) {  // Start from index 1 to skip head
    if (head.x == body_positions[i].x && head.y == body_positions[i].y) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Get the snake's head position
  Position head = snake.GetHeadPosition();
  
  // Get the food's position
  Position food_pos = food.GetPosition();
  
  // Check if head position matches food position
  return (head.x == food_pos.x && head.y == food_pos.y);
}

void Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) const {
  // This function is primarily for future extension
  // Current implementation doesn't modify state directly
  // but could be expanded to handle more complex game logic
  
  // Example of potential future use:
  // - Update score
  // - Handle level progression
  // - Manage game timers
  
  // For now, we just validate inputs and do nothing
  if (snake == nullptr || food == nullptr) {
    return;
  }
  
  // Additional validation could be added here if needed
}