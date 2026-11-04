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

bool Rules::CheckCollision(const Snake& snake) const {
  // Get the snake's head position
  Point head = snake.GetPosition();
  
  // Check if head collides with map boundaries
  if (!map_.IsWithinBounds(head)) {
    return true;
  }
  
  // Check if head collides with any body segment (excluding the head itself)
  const auto& body = snake.GetBody();
  // Skip the first element (head) when checking for collisions with body
  auto body_segments = body.begin() + 1;
  
  // Check if head position matches any body segment
  return std::any_of(body_segments, body.end(),
                     [&head](const Point& segment) { return segment == head; });
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Check if food is not consumed and snake head is at the same position as food
  if (food.IsConsumed()) {
    return false;
  }
  
  Point head = snake.GetPosition();
  Point food_pos = food.GetPosition();
  
  return head == food_pos;
}

void Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) {
  // This method could be used to update game state variables or trigger events
  // For now, it's a placeholder that does nothing
  // In a more complex implementation, it might handle score updates, level progression, etc.
}