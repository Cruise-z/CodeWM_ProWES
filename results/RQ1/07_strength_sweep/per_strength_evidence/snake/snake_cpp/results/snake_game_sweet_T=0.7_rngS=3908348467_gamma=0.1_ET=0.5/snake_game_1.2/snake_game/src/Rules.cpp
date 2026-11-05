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
    : score_(0) {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  const auto& head = snake.GetPosition();
  
  // Check if head is outside map boundaries
  if (!map.IsValidPosition(head[0], head[1])) {
    return true;
  }
  
  // Check if snake collides with itself
  // We skip the first element (head) since it's allowed to collide with itself
  const auto& body = snake.GetBody(); // This method needs to be added to Snake class
  for (size_t i = 1; i < body.size(); ++i) {
    if (body[i][0] == head[0] && body[i][1] == head[1]) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  if (food.IsConsumed()) {
    return false;
  }
  
  const auto& snake_head = snake.GetPosition();
  const auto& food_pos = food.GetPosition();
  
  return (snake_head[0] == food_pos[0] && snake_head[1] == food_pos[1]);
}

bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map, int32_t& score) const {
  // In a real implementation, this would contain more complex game state logic
  // For now, we'll just return true to continue the game
  return true;
}