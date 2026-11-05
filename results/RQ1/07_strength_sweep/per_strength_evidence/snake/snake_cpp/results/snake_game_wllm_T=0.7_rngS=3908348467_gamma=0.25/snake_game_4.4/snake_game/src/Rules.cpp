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

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  return CheckBoundaryCollision(snake, map) || CheckSelfCollision(snake);
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  if (!food.IsAvailable()) {
    return false;
  }
  
  Position snake_head = snake.GetHeadPosition();
  Position food_position = food.GetPosition();
  
  return (snake_head.x == food_position.x && snake_head.y == food_position.y);
}

void Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // Check for collisions
  if (CheckCollision(snake, map)) {
    // In a more complete implementation, this would trigger game over logic
    return;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake, food)) {
    // Consume the food
    food.Consume();
    
    // Grow the snake
    snake.Grow();
  }
}

bool Rules::CheckSelfCollision(const Snake& snake) const {
  return snake.HasCollisionWithSelf();
}

bool Rules::CheckBoundaryCollision(const Snake& snake, const Map& map) const {
  Position head = snake.GetHeadPosition();
  return !map.IsValidPosition(head);
}