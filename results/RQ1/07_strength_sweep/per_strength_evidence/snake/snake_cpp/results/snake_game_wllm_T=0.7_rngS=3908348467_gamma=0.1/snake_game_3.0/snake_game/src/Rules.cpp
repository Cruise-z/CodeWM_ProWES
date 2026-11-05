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

Rules::Rules()
    : is_running_(true) {
}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  Point head = snake.GetPosition();
  
  // Check if head is outside map boundaries
  if (!map.IsWithinBounds(head.x, head.y)) {
    return true;
  }
  
  // Check if head collides with any body segment (excluding head itself)
  const auto& body = snake.GetBody();
  return std::any_of(body.begin() + 1, body.end(),
                     [&head](const Point& p) { return p.x == head.x && p.y == head.y; });
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Check if snake head is at the same position as food
  Point head = snake.GetPosition();
  Point food_pos = food.GetPosition();
  
  return head.x == food_pos.x && head.y == food_pos.y;
}

bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // Check for collisions
  if (CheckCollision(snake, map)) {
    is_running_ = false;
    return false;
  }
  
  // Check if food was consumed
  if (CheckFoodConsumption(snake, food)) {
    // Grow the snake
    snake.Grow();
    
    // Consume the food
    food.Consume();
    
    // Generate new food
    food.Generate(snake, map.GetWidth(), map.GetHeight());
  }
  
  return is_running_;
}