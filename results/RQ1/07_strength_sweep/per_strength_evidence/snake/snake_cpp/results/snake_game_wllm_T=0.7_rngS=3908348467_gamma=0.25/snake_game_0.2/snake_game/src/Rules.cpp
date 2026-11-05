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
  // Check for self-collision
  if (snake.CheckSelfCollision()) {
    return true;
  }
  
  // Get the head position
  Position head = snake.GetHeadPosition();
  
  // Check if head position is outside map boundaries
  return !map_.IsValidPosition({head.x, head.y});
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // If no food is present, return false
  if (!food.IsPresent()) {
    return false;
  }
  
  // Get the head position of the snake
  Position head = snake.GetHeadPosition();
  
  // Get the food position
  std::pair<int, int> food_pos = food.GetPosition();
  
  // Check if snake head occupies the same position as food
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
    food.Generate(map_); // Generate new food
  }
  
  // If we reach here, game continues
  return true;
}