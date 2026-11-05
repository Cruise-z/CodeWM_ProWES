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

Rules::Rules() = default;

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  return CheckSelfCollision(snake) || CheckBoundaryCollision(snake, map);
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  Position snake_head = snake.GetHeadPosition();
  Position food_pos = food.GetPosition();
  return (snake_head.x == food_pos.x && snake_head.y == food_pos.y);
}

void Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // Check if food is consumed
  if (CheckFoodConsumption(snake, food)) {
    // Grow the snake
    snake.Grow();
    
    // Consume the food
    food.Consume();
    
    // Generate new food
    food.Generate();
  }
}

bool Rules::CheckSelfCollision(const Snake& snake) const {
  Position head = snake.GetHeadPosition();
  // Check if head collides with any body segment (excluding head itself)
  for (size_t i = 1; i < snake.GetSegments().size(); ++i) {
    if (snake.GetSegments()[i].x == head.x && snake.GetSegments()[i].y == head.y) {
      return true;
    }
  }
  return false;
}

bool Rules::CheckBoundaryCollision(const Snake& snake, const Map& map) const {
  Position head = snake.GetHeadPosition();
  return !map.IsWithinBounds(head);
}