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

Rules::Rules(const Map& map)
    : map_(map) {}

bool Rules::CheckCollision(const Snake& snake) const {
  // Check collision with map boundaries
  Point head = snake.GetHeadPosition();
  if (!map_.IsValidPosition(head)) {
    return true;
  }
  
  // Check collision with self
  return snake.HasCollisionWithSelf();
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  if (!food.IsActive()) {
    return false;
  }
  
  Point head = snake.GetHeadPosition();
  Point food_pos = food.GetPosition();
  
  return head == food_pos;
}

void Rules::UpdateGameState(Snake& snake, Food& food, bool& game_over, int32_t& score) const {
  // This method could be extended to handle more complex game state updates
  // For now, it's a placeholder that could be expanded in the future
  // Collision checking and food consumption are handled elsewhere in the game loop
}