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

bool Rules::checkCollision(const Snake& snake) const {
  // Check if snake head collides with boundaries
  Position head_position = snake.getHeadPosition();
  if (!map_.isValidPosition(head_position)) {
    return true;
  }

  // Check if snake head collides with its own body
  std::vector<Position> body = snake.getBody();
  // Skip the head (index 0) when checking for collisions with body
  for (size_t i = 1; i < body.size(); ++i) {
    if (body[i] == head_position) {
      return true;
    }
  }

  return false;
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
  Position head_position = snake.getHeadPosition();
  return food.isAtPosition(head_position);
}

void Rules::updateGameState(Snake& snake, Food& food, const Map& map) const {
  // This method currently does nothing, but can be extended for more complex game logic
  // For example, handling score updates, level progression, etc.
}