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

Rules::Rules() : is_collision_(false) {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  Position head = snake.GetHeadPosition();
  
  // Check if head is out of bounds
  if (!map.IsWithinBounds(head)) {
    return true;
  }
  
  // Check if head collides with snake body
  if (map.IsCollisionWithSnake(head, snake)) {
    return true;
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  Position head = snake.GetHeadPosition();
  return food.IsAtPosition(head);
}

void Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) {
  // Reset collision flag
  is_collision_ = false;
  
  // Check for collisions
  if (CheckCollision(*snake, map)) {
    is_collision_ = true;
  }
}