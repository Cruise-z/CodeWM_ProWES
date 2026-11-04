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

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  return CheckSelfCollision(snake) || CheckBoundaryCollision(snake, map);
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  return food.IsConsumed(snake);
}

void Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) const {
  // This method could be extended to handle more complex game state updates
  // For now, it serves as a placeholder for potential future enhancements
  // that might affect snake growth, food regeneration, or other game mechanics
}

bool Rules::CheckSelfCollision(const Snake& snake) const {
  auto body = snake.GetBody();
  if (body.empty()) {
    return false;
  }
  
  auto head = body.front();
  // Check if head collides with any body segment (excluding head itself)
  for (size_t i = 1; i < body.size(); ++i) {
    if (body[i] == head) {
      return true;
    }
  }
  return false;
}

bool Rules::CheckBoundaryCollision(const Snake& snake, const Map& map) const {
  auto head_position = snake.GetHeadPosition();
  return !map.IsWithinBounds(head_position);
}

}  // namespace snake_game