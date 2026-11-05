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

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Check if snake head is out of bounds
  Point head = snake.GetHeadPosition();
  if (!map.IsWithinBounds({head.x, head.y})) {
    return true;
  }
  
  // Check if snake collides with itself
  return snake.CheckSelfCollision();
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Check if snake head is at food position
  return food.IsAtPosition(snake.GetHeadPosition());
}

void Rules::UpdateGameState(bool& game_over, const Snake& snake, const Map& map, const Food& food) const {
  // Check for collisions
  if (CheckCollision(snake, map)) {
    game_over = true;
    return;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake, food)) {
    // Game continues, no need to set game_over
    return;
  }
  
  // No collision, no food consumption - game continues
  game_over = false;
}

bool Rules::PositionsEqual(const std::pair<int, int>& pos1, const std::pair<int, int>& pos2) const {
  return pos1.first == pos2.first && pos1.second == pos2.second;
}