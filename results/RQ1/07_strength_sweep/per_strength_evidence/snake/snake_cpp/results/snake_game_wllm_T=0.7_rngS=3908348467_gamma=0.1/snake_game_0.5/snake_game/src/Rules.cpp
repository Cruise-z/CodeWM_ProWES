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
    : is_running_(true) {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  Point head = snake.GetHead();
  
  // Check if head is outside map bounds
  if (!map.IsWithinBounds(head)) {
    return true;
  }
  
  // Check if head collides with any body segment (excluding the head itself)
  std::vector<Point> segments = snake.GetSegments();
  // Skip the first element (head) when checking for collisions
  for (size_t i = 1; i < segments.size(); ++i) {
    if (segments[i].x == head.x && segments[i].y == head.y) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // If no food is available, return false
  if (!food.IsAvailable()) {
    return false;
  }
  
  // Get snake head position and food position
  Point snake_head = snake.GetHead();
  Point food_position = food.GetPosition();
  
  // Check if they occupy the same position
  return (snake_head.x == food_position.x && snake_head.y == food_position.y);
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
    food.Generate(snake);
  }
  
  return is_running_;
}