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
  // Get snake's head position
  Position head_position = snake.GetHeadPosition();
  
  // Check if head position is outside map boundaries
  if (!map_.IsValidPosition({head_position.x, head_position.y})) {
    return true;
  }
  
  // Check if head position collides with any body segment (excluding head itself)
  auto body = snake.GetBody();
  for (size_t i = 1; i < body.size(); ++i) {  // Start from index 1 to skip head
    if (body[i].x == head_position.x && body[i].y == head_position.y) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Get snake's head position
  Position head_position = snake.GetHeadPosition();
  
  // Get food position
  auto food_position = food.GetPosition();
  
  // Check if snake head position matches food position
  return (food_position.first == head_position.x && food_position.second == head_position.y);
}

void Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) {
  // This method currently does nothing, but could be extended to handle more complex game state updates
  // For now, it's a placeholder for potential future expansion
}