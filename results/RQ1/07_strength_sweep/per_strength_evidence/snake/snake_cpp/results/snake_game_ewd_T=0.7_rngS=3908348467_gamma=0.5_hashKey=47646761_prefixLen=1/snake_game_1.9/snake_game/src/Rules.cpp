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
    : game_over_(false) {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  auto head = snake.GetHeadPosition();
  
  // Check if head is outside map boundaries
  if (!map.IsValidPosition(head)) {
    return true;
  }
  
  // Check if snake collides with itself
  auto positions = snake.GetPositions();
  // Remove the head from positions to avoid checking head against itself
  positions.erase(positions.begin());
  
  // Check if head position matches any body segment
  return std::find(positions.begin(), positions.end(), head) != positions.end();
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Check if snake head position matches food position
  return snake.GetHeadPosition() == food.GetPosition();
}

void Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) {
  // Check for collisions
  if (CheckCollision(*snake, map)) {
    game_over_ = true;
    return;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(*snake, *food)) {
    snake->Grow();
    food->Consume();
  }
}