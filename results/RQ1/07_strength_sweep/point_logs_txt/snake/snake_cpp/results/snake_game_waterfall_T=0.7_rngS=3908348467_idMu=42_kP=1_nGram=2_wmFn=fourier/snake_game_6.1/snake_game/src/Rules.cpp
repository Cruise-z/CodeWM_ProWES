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

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Check if snake head collides with its own body
  if (IsSelfCollision(snake)) {
    return true;
  }
  
  // Check if snake head is out of map bounds
  if (IsBoundaryCollision(snake, map)) {
    return true;
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  Position snake_head = snake.GetHeadPosition();
  Position food_pos = food.GetPosition();
  
  // Check if snake head position matches food position
  return (snake_head.x == food_pos.x && snake_head.y == food_pos.y);
}

void Rules::UpdateGameState(Snake* snake, Food* food, Map* map) const {
  // This method could be extended to handle more complex game state updates
  // For now, it serves as a placeholder for potential future extensions
  // that might involve scoring, level progression, etc.
}

bool Rules::IsSelfCollision(const Snake& snake) const {
  Position head = snake.GetHeadPosition();
  
  // Start from index 1 to avoid comparing head with itself
  for (size_t i = 1; i < snake.GetLength(); ++i) {
    Position segment = snake.GetSegment(i);
    if (segment.x == head.x && segment.y == head.y) {
      return true;
    }
  }
  
  return false;
}

bool Rules::IsBoundaryCollision(const Snake& snake, const Map& map) const {
  Position head = snake.GetHeadPosition();
  return !map.IsInBounds(head);
}