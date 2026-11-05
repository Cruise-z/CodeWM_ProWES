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
#include <stdexcept>

Rules::Rules() {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  Position head = snake.GetPosition();
  
  // Check if head is outside the map boundaries
  if (!map.IsWithinBounds(head)) {
    return true;
  }
  
  // Check if head collides with any body segment (excluding the head itself)
  const auto body = snake.GetBody();
  // Start from index 1 to skip the head
  for (size_t i = 1; i < body.size(); ++i) {
    if (head.x == body[i].x && head.y == body[i].y) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  Position snake_head = snake.GetPosition();
  return food.Consume(snake_head);
}

bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map, int& score) const {
  // Check for collision
  if (CheckCollision(snake, map)) {
    return false;  // Game over
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake, food)) {
    snake.Grow();
    food.Generate(snake, map.GetWidth(), map.GetHeight());
    score += 10;
  }
  
  // Check if max score is reached
  if (score >= kMaxScore) {
    return false;  // Game over
  }
  
  return true;  // Continue game
}