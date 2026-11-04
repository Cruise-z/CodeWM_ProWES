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
#include "Snake.h"
#include "Food.h"
#include "Map.h"

Rules::Rules() = default;

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Check boundary collision
  auto head_position = snake.GetHeadPosition();
  if (!map.IsValidPosition(head_position)) {
    return true;
  }
  
  // Check self collision
  return CheckSelfCollision(snake);
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  if (!food.IsActive()) {
    return false;
  }
  
  auto snake_head = snake.GetHeadPosition();
  auto food_position = food.GetPosition();
  
  return snake_head == food_position;
}

void Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // Check if food was consumed
  if (CheckFoodConsumption(snake, food)) {
    // Grow the snake
    snake.Grow();
    
    // Consume the food
    food.Consume();
    
    // Generate new food
    food.Generate(map.GetWidth(), map.GetHeight());
  }
}

bool Rules::CheckSelfCollision(const Snake& snake) const {
  auto head_position = snake.GetHeadPosition();
  auto body_segments = snake.GetBodySegments();
  
  // Skip the head (index 0) when checking for collisions
  for (size_t i = 1; i < body_segments.size(); ++i) {
    if (body_segments[i] == head_position) {
      return true;
    }
  }
  
  return false;
}