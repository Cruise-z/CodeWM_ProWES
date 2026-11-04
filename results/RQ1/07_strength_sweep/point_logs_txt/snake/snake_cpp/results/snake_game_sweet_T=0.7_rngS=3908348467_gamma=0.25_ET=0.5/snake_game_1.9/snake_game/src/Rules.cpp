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

Rules::Rules() {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  Position head = snake.GetHeadPosition();
  
  // Check if head is outside map boundaries
  if (!map.IsWithinBounds(head)) {
    return true;
  }
  
  // Check if head collides with any body segment
  // Start from index 1 to skip the head itself
  for (size_t i = 1; i < snake.GetLength(); ++i) {
    if (head.x == snake.GetSegment(i).x && head.y == snake.GetSegment(i).y) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  Position head = snake.GetHeadPosition();
  Position food_pos = food.GetPosition();
  
  return (head.x == food_pos.x && head.y == food_pos.y);
}

bool Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) {
  // In a more complex game, this might update scores, levels, etc.
  // For now, we just return true to indicate the game should continue
  return true;
}