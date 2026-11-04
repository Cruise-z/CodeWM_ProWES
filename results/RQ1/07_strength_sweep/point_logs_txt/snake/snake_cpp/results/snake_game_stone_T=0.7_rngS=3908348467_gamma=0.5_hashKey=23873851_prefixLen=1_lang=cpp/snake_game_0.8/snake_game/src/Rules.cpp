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

Rules::Rules() : move_count_(0) {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  Point head = snake.GetHead();
  
  // Check if head is outside the map boundaries
  if (!map.IsInside(head)) {
    return true;
  }
  
  // Check if head collides with any body segment (excluding the head itself)
  const auto body = snake.GetBody();
  // Start from index 1 to skip the head
  for (size_t i = 1; i < body.size(); ++i) {
    if (body[i].x == head.x && body[i].y == head.y) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  Point head = snake.GetHead();
  return food.IsConsumed(head);
}

bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // Increment move counter
  move_count_++;
  
  // Check if maximum moves reached (safety measure)
  if (move_count_ > kMaxMoves) {
    return false;
  }
  
  // Check for collisions
  if (CheckCollision(snake, map)) {
    return false;
  }
  
  // Check if food was consumed
  if (CheckFoodConsumption(snake, food)) {
    // Grow the snake when food is eaten
    snake.Grow();
    // Generate new food
    food.Generate(snake);
  }
  
  // Move the snake forward
  // Note: In a real implementation, this would be called with a direction
  // For now, we assume it's handled elsewhere or by a different mechanism
  
  return true;
}