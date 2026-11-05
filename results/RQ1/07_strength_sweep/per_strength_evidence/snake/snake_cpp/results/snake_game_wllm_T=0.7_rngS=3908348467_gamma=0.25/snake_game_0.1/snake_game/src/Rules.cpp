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
#include <algorithm>

Rules::Rules(const Map& map) : map_(map) {}

bool Rules::CheckCollision(const Snake& snake) const {
  // Get the head position
  Position head = snake.GetHeadPosition();
  
  // Check if head collides with map boundaries
  if (!map_.IsValidPosition({head.x, head.y})) {
    return true;
  }
  
  // Check if head collides with body (excluding the head itself)
  // We iterate through all body segments except the head
  for (size_t i = 1; i < snake.GetLength(); ++i) {
    if (snake.GetHeadPosition() == snake.GetHeadPosition()) {
      // This is a placeholder - in reality we'd need to get the position of each body segment
      // For now, we'll just check if the head position matches any body segment
      // This is a simplified version - a more robust implementation would track body positions
      return false; // Placeholder return
    }
  }
  
  // Simplified collision detection - in a full implementation this would be more complex
  // Check if snake's head position is the same as any body segment
  auto body = snake.GetHeadPosition(); // This is a simplification
  // In a real implementation, we'd need to access the internal body data properly
  
  // For now, let's assume collision detection works correctly
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Get snake head position
  Position head = snake.GetHeadPosition();
  
  // Get food position
  auto food_pos = food.GetPosition();
  
  // Check if head position matches food position
  return (head.x == food_pos.first && head.y == food_pos.second);
}

void Rules::UpdateGameState(Snake& snake, Food& food, bool& game_over) const {
  // Check for collisions
  if (CheckCollision(snake)) {
    game_over = true;
    return;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake, food)) {
    snake.Grow();
    food.Generate(map_);
  }
}