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
  
  // Check if head is within map boundaries
  if (!map_.IsWithinBounds(head)) {
    return true;
  }
  
  // Check if snake collides with itself
  // Iterate through all body segments except the head
  const auto& body = snake.GetBody();
  for (size_t i = 1; i < body.size(); ++i) {
    if (body[i] == head) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Check if food is available
  if (!food.IsAvailable()) {
    return false;
  }
  
  // Get the head position of the snake
  Point head = snake.GetHeadPosition();
  
  // Check if head position matches food position
  return head == food.GetPosition();
}

void Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // Check for collisions
  if (CheckCollision(snake)) {
    // Game over logic would go here
    return;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake, food)) {
    snake.Grow();
    food.Consume();
    food.Generate(map);
  }
}