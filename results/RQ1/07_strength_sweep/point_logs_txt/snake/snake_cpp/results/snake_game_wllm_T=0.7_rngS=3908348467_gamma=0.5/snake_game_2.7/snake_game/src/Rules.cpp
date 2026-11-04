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
  if (!food.IsActive()) {
    return false;
  }
  
  auto snake_head = snake.GetHeadPosition();
  auto food_position = food.GetPosition();
  
  return snake_head == food_position;
}

bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // Check if food is consumed
  if (CheckFoodConsumption(snake, food)) {
    snake.Grow();
    food.Consume();
    food.Generate(map.GetWidth(), map.GetHeight());
  }
  
  // Check for collisions
  if (CheckCollision(snake, map)) {
    return false; // Game over
  }
  
  return true; // Game continues
}

bool Rules::CheckSelfCollision(const Snake& snake) const {
  auto body_segments = snake.GetBodySegments();
  
  // Get the head position
  auto head = body_segments.front();
  
  // Check if head collides with any body segment (excluding head itself)
  for (size_t i = 1; i < body_segments.size(); ++i) {
    if (head == body_segments[i]) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckBoundaryCollision(const Snake& snake, const Map& map) const {
  auto head_position = snake.GetHeadPosition();
  return !map.IsValidPosition(head_position);
}