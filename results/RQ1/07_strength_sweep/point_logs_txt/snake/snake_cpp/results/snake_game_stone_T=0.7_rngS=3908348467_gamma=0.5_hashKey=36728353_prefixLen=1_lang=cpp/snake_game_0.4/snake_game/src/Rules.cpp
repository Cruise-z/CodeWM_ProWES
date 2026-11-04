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
  
  // Check if head collides with any body segment (excluding the head itself)
  const auto& body = snake.GetBody();
  for (size_t i = 1; i < body.size(); ++i) {
    if (head == body[i]) {
      return true;  // Collision with self
    }
  }
  
  // Check if head is outside map boundaries
  if (!map_.IsValidPosition(head)) {
    return true;  // Collision with boundary
  }
  
  return false;  // No collision
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Check if food is alive (not consumed)
  if (!food.IsAlive()) {
    return false;
  }
  
  // Get the head position of the snake
  Point head = snake.GetHeadPosition();
  
  // Get the position of the food
  Point food_pos = food.GetPosition();
  
  // Check if snake head is at the same position as food
  return head == food_pos;
}

void Rules::UpdateGameState(Snake& snake, Food& food, bool& game_over, int& score) const {
  // Check for collisions
  if (CheckCollision(snake)) {
    game_over = true;
    return;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake, food)) {
    snake.Grow();
    food.Consume();
    score += 10;
  }
}