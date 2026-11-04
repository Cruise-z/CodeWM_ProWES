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
    : map_(map) {
}

bool Rules::CheckCollision(const Snake& snake) const {
  // Get the snake's head position
  Point head_position = snake.GetPosition();
  
  // Check if head is outside map boundaries
  if (!map_.IsWithinBounds(head_position)) {
    return true;
  }
  
  // Check if snake collides with itself
  // We skip the first element (head) since it's always equal to itself
  auto body = snake.GetBody();
  for (size_t i = 1; i < body.size(); ++i) {
    if (body[i] == head_position) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  return food.IsConsumed(snake);
}

void Rules::UpdateGameState(Snake& snake, Food& food, bool& game_over) const {
  // In this simple implementation, we don't need to do anything special
  // The game state is updated through the main game loop in Game.cpp
  // This function could be extended to handle more complex game state transitions
}