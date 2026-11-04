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
  // Get the snake's head position
  Point head = snake.GetHeadPosition();
  
  // Check if head is outside the map boundaries
  if (!map_.IsWithinBounds(head.x, head.y)) {
    return true; // Collision with wall
  }
  
  // Check if snake collides with itself
  if (snake.HasCollisionWithSelf()) {
    return true; // Collision with self
  }
  
  return false; // No collision
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // If food is not active, it cannot be consumed
  if (!food.IsActive()) {
    return false;
  }
  
  // Get positions of snake head and food
  Point snake_head = snake.GetHeadPosition();
  std::pair<int, int> food_position = food.GetPosition();
  
  // Check if snake head position matches food position
  return (snake_head.x == food_position.first && 
          snake_head.y == food_position.second);
}

bool Rules::UpdateGameState(Snake* snake, Food* food) const {
  // In a more complex game, this might handle scoring, level progression, etc.
  // For now, we just return true to indicate game should continue
  return true;
}