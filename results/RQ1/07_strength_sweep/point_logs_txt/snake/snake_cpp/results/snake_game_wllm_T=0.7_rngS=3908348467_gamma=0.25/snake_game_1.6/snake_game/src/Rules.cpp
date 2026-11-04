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

Rules::Rules()
    : is_running_(true) {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  Position head = snake.GetHead();
  
  // Check if head is outside the map boundaries
  if (!map.IsValidPosition(head)) {
    return true;
  }
  
  // Check if head collides with any body segment
  // Skip the first segment (head) when checking for collisions
  for (size_t i = 1; i < snake.GetLength(); ++i) {
    Position segment = snake.GetSegment(i);
    if (head.x == segment.x && head.y == segment.y) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  if (!food.IsAvailable()) {
    return false;
  }
  
  Position head = snake.GetHead();
  Position food_pos = food.GetPosition();
  
  return (head.x == food_pos.x && head.y == food_pos.y);
}

void Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) {
  // In a more complex implementation, this could handle:
  // - Score updates
  // - Level progression
  // - Game speed changes
  // For now, we just ensure the snake and food are properly updated
  
  // If food was consumed, mark it as unavailable
  if (CheckFoodConsumption(*snake, *food)) {
    food->Consume();
  }
  
  // Update map with current snake segments for collision detection
  // Note: This is a simplified version; in a full implementation,
  // the map might track snake segments more efficiently
  // For now, we'll assume the map doesn't need to store snake segments
  // since collision checking is done via the snake itself
}