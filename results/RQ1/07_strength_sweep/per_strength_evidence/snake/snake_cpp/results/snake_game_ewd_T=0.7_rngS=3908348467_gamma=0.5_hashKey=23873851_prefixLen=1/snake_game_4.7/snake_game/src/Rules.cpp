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

namespace snake_game {

Rules::Rules() = default;

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  return CheckSelfCollision(snake) || CheckBoundaryCollision(snake, map);
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  return food.IsConsumed(snake.GetHeadPosition());
}

bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // Check if snake has collided
  if (CheckCollision(snake, map)) {
    return false;
  }
  
  // Check if food has been consumed
  if (CheckFoodConsumption(snake, food)) {
    snake.Grow();
    food.Generate(snake.GetSegments());
  }
  
  return true;
}

bool Rules::CheckSelfCollision(const Snake& snake) const {
  const auto& segments = snake.GetSegments();
  if (segments.size() < 2) {
    return false;
  }
  
  // Check if head collides with any body segment
  const auto head = segments.front();
  for (size_t i = 1; i < segments.size(); ++i) {
    if (segments[i] == head) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckBoundaryCollision(const Snake& snake, const Map& map) const {
  const auto head = snake.GetHeadPosition();
  return map.IsCollision(head);
}

}  // namespace snake_game