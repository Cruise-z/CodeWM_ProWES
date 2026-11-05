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
  // Check if snake head is out of bounds
  Point head = snake.GetHeadPosition();
  if (!map_.IsWithinBounds(head.x, head.y)) {
    return true;
  }
  
  // Check if snake collides with itself
  return snake.HasCollisionWithSelf();
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  return food.IsConsumed(snake);
}

bool Rules::UpdateGameState(Snake& snake, Food& food) const {
  // Check for collisions
  if (CheckCollision(snake)) {
    return false; // Game over
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake, food)) {
    snake.Grow();
    food.Generate(map_);
  }
  
  return true; // Game continues
}