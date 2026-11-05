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
    : ticks_(0) {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  Point head = snake.GetHead();
  
  // Check if head is outside map bounds
  if (!map.IsWithinBounds(head)) {
    return true;
  }
  
  // Check if head collides with any part of the snake's body
  std::vector<Point> segments = snake.GetSegments();
  // Skip the first segment (head) since we're checking if head collides with body
  for (size_t i = 1; i < segments.size(); ++i) {
    if (head == segments[i]) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // If food is already consumed, it cannot be consumed again
  if (food.IsConsumed()) {
    return false;
  }
  
  // Get snake head position
  Point head = snake.GetHead();
  
  // Get food position
  Point food_pos = food.GetPosition();
  
  // Check if head and food are at the same position
  return head == food_pos;
}

bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // Increment tick counter
  ticks_++;
  
  // Check if maximum ticks reached
  if (ticks_ >= kMaxTicks) {
    return false;
  }
  
  // If food was consumed, mark it as such
  if (CheckFoodConsumption(snake, food)) {
    food.Consume();
  }
  
  // Game continues
  return true;
}