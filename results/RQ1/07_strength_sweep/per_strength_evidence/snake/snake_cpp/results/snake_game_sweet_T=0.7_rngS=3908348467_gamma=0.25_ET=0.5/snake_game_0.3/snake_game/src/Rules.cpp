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
  // Get the head position
  Point head = snake.GetHeadPosition();
  
  // Check if head is out of bounds
  if (!map_.IsWithinBounds(head)) {
    return true;
  }
  
  // Check if head collides with any body segment
  auto body_positions = snake.GetBodyPositions();
  // Skip the head (first element) when checking for collisions with body
  body_positions.erase(body_positions.begin());
  
  return std::find(body_positions.begin(), body_positions.end(), head) 
         != body_positions.end();
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  return food.IsConsumed(snake);
}

bool Rules::UpdateGameState(Snake& snake, Food& food, bool& game_over) const {
  // This function could be extended to handle more complex game state updates
  // For now, it just checks for collisions which sets game_over
  
  // Check for collisions
  if (CheckCollision(snake)) {
    game_over = true;
    return true;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake, food)) {
    snake.Grow();
    food.Generate(map_);
    return true;
  }
  
  return false;
}