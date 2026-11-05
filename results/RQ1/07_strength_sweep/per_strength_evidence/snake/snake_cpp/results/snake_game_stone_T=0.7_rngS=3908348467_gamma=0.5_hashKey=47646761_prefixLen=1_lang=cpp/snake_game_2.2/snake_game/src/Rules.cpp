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
  // Get the snake's head position
  Point head = snake.GetPosition();
  
  // Check if head collides with boundaries
  if (!map_.IsWithinBounds(head)) {
    return true;
  }
  
  // Check if head collides with any body segment (excluding head itself)
  std::vector<Point> body = snake.GetBody();
  for (size_t i = 1; i < body.size(); ++i) {  // Start from index 1 to skip head
    if (body[i] == head) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // If food is already eaten, it cannot be consumed
  if (food.IsEaten()) {
    return false;
  }
  
  // Get positions of snake head and food
  Point snake_head = snake.GetPosition();
  Point food_position = food.GetPosition();
  
  // Check if snake head is at the same position as food
  return snake_head == food_position;
}

bool Rules::UpdateGameState(Snake& snake, Food& food) const {
  // In a real implementation, this might check for win conditions,
  // score updates, or other game state changes
  // For now, just return true to indicate game should continue
  return true;
}