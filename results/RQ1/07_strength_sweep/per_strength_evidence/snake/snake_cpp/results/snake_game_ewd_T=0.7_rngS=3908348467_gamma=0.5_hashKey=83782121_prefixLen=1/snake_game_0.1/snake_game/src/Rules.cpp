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
  
  // Check if head collides with any body segment (excluding the head itself)
  std::vector<Point> body = snake.GetBody();
  // Skip the first element (head) when checking for collisions
  auto head_it = body.begin();
  ++head_it; // Move to the second element (first body segment)
  
  // Check if head position matches any body segment
  return std::find(head_it, body.end(), head_position) != body.end();
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  return food.IsConsumed(snake);
}

void Rules::UpdateGameState(Snake& snake, Food& food, bool& game_over) const {
  // This method could be extended to handle more complex game state updates
  // For now, it's a placeholder that could be expanded in the future
  // The actual game loop controls the overall state transition
}