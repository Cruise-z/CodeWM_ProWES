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

Rules::Rules() = default;

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  Point head = snake.GetHead();
  
  // Check if head is outside map bounds
  if (!map.IsWithinBounds(head)) {
    return true;
  }
  
  // Check if head collides with any body segment (excluding the head itself)
  const std::vector<Point> segments = snake.GetSegments();
  auto head_it = segments.begin();
  ++head_it; // Skip the head segment
  
  return std::any_of(
      head_it,
      segments.end(),
      [&head](const Point& segment) {
        return segment.x == head.x && segment.y == head.y;
      });
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Get the snake's head position
  Point head = snake.GetHead();
  
  // Get the food position
  Point food_pos = food.GetPosition();
  
  // Check if head position matches food position
  return head.x == food_pos.x && head.y == food_pos.y;
}

bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // Check if snake has exceeded maximum length
  if (snake.GetSize() > kMaxSnakeLength) {
    return false;
  }
  
  // If food is consumed, grow the snake
  if (food.IsConsumed()) {
    snake.Grow();
  }
  
  // Return true to indicate game should continue
  return true;
}