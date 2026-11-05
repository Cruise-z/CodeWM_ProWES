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

Rules::Rules() : game_over_(false) {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  Point head = snake.GetHeadPosition();
  
  // Check if head is out of bounds
  if (!map.IsWithinBounds(head.x, head.y)) {
    return true;
  }
  
  // Check if snake collides with itself
  // Start from the second segment since head position is checked above
  for (size_t i = 1; i < snake.GetLength(); ++i) {
    Point segment = snake.GetSegment(i);
    if (segment.x == head.x && segment.y == head.y) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // If food is not active, it cannot be consumed
  if (!food.IsActive()) {
    return false;
  }
  
  // Get the snake's head position
  Point head = snake.GetHeadPosition();
  
  // Get food position
  std::pair<int, int> food_pos = food.GetPosition();
  
  // Check if snake head is at the same position as food
  return (head.x == food_pos.first && head.y == food_pos.second);
}

bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // Check for collisions
  if (CheckCollision(snake, map)) {
    game_over_ = true;
    return false;
  }
  
  // Check if food is consumed
  if (CheckFoodConsumption(snake, food)) {
    // Grow the snake
    snake.Grow();
    
    // Consume the food
    food.Consume();
    
    // Generate new food
    food.Generate(map.GetWidth(), map.GetHeight(), snake);
  }
  
  return !game_over_;
}