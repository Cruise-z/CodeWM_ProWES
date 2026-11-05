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

Rules::Rules() = default;

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Check if snake head is out of bounds
  if (!map.IsWithinBounds(snake.GetHeadPosition())) {
    return true;
  }
  
  // Check if snake collides with itself
  return CheckSelfCollision(snake);
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  const Point& snake_head = snake.GetHeadPosition();
  const Point& food_pos = food.GetPosition();
  
  return (snake_head.x == food_pos.x && snake_head.y == food_pos.y);
}

void Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // Currently does nothing, but could be extended to handle game state updates
  // such as scoring, level progression, etc.
}

bool Rules::CheckSelfCollision(const Snake& snake) const {
  const Point& head = snake.GetHeadPosition();
  
  // Start from index 1 to skip the head
  for (size_t i = 1; i < snake.segments_.size(); ++i) {
    if (snake.segments_[i].x == head.x && snake.segments_[i].y == head.y) {
      return true;
    }
  }
  
  return false;
}