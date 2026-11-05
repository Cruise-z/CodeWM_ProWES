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
  // Check if snake head is out of bounds
  Position head = snake.GetHeadPosition();
  if (!map_.IsValidPosition({head.x, head.y})) {
    return true;
  }
  
  // Check if snake collides with itself
  return snake.CheckSelfCollision();
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Check if food is present
  if (!food.IsPresent()) {
    return false;
  }
  
  // Get snake head position
  Position head = snake.GetHeadPosition();
  
  // Get food position
  auto food_pos = food.GetPosition();
  
  // Check if head position matches food position
  return (head.x == food_pos.first && head.y == food_pos.second);
}

bool Rules::UpdateGameState(Snake& snake, Food& food) const {
  // Check for collisions
  if (CheckCollision(snake)) {
    return false; // Game over due to collision
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake, food)) {
    snake.Grow();
    food.Consume();
    food.Generate(map_); // Generate new food after consumption
  }
  
  // Game continues
  return true;
}