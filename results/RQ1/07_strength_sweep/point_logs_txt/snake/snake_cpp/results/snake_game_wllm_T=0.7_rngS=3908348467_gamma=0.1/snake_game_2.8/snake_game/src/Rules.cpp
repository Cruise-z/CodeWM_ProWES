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
  Point head = snake.GetPosition();
  
  // Check if head is outside map boundaries
  if (!map.IsWithinBounds(head)) {
    return true;
  }
  
  // Check if head collides with any body segment (excluding the head itself)
  const auto& body = snake.GetBody();
  // Start from index 1 to skip the head
  for (size_t i = 1; i < body.size(); ++i) {
    if (head == body[i]) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Check if snake head is at the same position as food
  return snake.GetPosition() == food.GetPosition();
}

bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // Check if snake has grown beyond maximum allowed length
  if (snake.GetBody().size() > kMaxSnakeLength) {
    return false;
  }
  
  // If food is consumed, generate new food
  if (food.IsConsumed()) {
    food.Generate(snake, map.GetSize());
  }
  
  return true;
}