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
  // Check if snake head is out of bounds
  Position head_pos = snake.GetHeadPosition();
  if (!map.IsValidPosition(head_pos)) {
    return true;
  }
  
  // Check if snake has collided with itself
  return snake.HasCollidedWithSelf();
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  Position snake_head = snake.GetHeadPosition();
  Position food_pos = food.GetPosition();
  
  // Check if snake head position matches food position
  return (snake_head.x == food_pos.x && snake_head.y == food_pos.y);
}

void Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // Check for collisions
  if (CheckCollision(snake, map)) {
    // In a more complex game, this might trigger game over logic
    // For now, we just return as the game loop will handle termination
    return;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake, food)) {
    snake.Grow();
    food.Consume();
    food.Generate(map);
  }
}