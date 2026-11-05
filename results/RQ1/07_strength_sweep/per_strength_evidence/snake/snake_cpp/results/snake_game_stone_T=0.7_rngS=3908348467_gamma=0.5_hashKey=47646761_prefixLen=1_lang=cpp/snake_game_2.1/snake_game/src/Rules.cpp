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
  Point head = snake.GetPosition();
  
  // Check if head collides with boundaries
  if (!map_.IsWithinBounds(head)) {
    return true;
  }
  
  // Check if head collides with body (excluding the head itself)
  std::vector<Point> body = snake.GetBody();
  // Skip the first element (head) when checking collision with body
  auto head_it = body.begin();
  ++head_it;  // Move to second element (first body segment)
  
  // Find if any body segment matches the head position
  auto collision_it = std::find(head_it, body.end(), head);
  if (collision_it != body.end()) {
    return true;
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Check if snake head position matches food position
  Point snake_head = snake.GetPosition();
  Point food_position = food.GetPosition();
  
  return (snake_head.x == food_position.x && snake_head.y == food_position.y);
}

bool Rules::UpdateGameState(Snake& snake, Food& food) const {
  // In a more complex game, this could handle scoring, level progression, etc.
  // For now, just return true to indicate game should continue
  return true;
}