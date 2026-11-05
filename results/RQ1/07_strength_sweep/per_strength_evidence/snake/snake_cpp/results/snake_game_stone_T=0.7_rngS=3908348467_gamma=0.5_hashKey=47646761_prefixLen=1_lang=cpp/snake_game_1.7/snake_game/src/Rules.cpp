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
#include <cassert>

Rules::Rules(const Map& map) : map_(map) {}

bool Rules::CheckCollision(const Snake& snake) const {
  if (snake.GetLength() == 0) {
    return false;
  }

  // Get the head position
  Position head = snake.GetHeadPosition();
  
  // Check if head is out of bounds
  if (!map_.IsWithinBounds(head)) {
    return true;
  }
  
  // Check if head collides with any body segment (excluding the head itself)
  // We start from index 1 to skip the head segment
  for (size_t i = 1; i < snake.GetLength(); ++i) {
    Position segment = snake.GetBodySegment(i);
    if (segment.x == head.x && segment.y == head.y) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  if (!food.IsPresent()) {
    return false;
  }
  
  Position head = snake.GetHeadPosition();
  Position food_pos = food.GetPosition();
  
  return (head.x == food_pos.x && head.y == food_pos.y);
}

void Rules::UpdateGameState(Snake* snake, Food* food) const {
  assert(snake != nullptr);
  assert(food != nullptr);
  
  // In a more complex game, this could update scores, timers, etc.
  // For now, it just ensures the snake and food objects are in a consistent state
}