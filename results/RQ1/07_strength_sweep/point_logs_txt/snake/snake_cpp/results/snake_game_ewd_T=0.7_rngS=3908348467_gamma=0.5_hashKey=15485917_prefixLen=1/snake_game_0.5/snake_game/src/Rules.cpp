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
  // Get the head position of the snake
  Point head_position = snake.GetHeadPosition();
  
  // Check if head collides with map boundaries
  if (map.IsCollision(head_position)) {
    return true;
  }
  
  // Check if head collides with any part of the snake's body
  std::vector<Point> segments = snake.GetSegments();
  // Skip the first segment (head) when checking for self-collision
  for (size_t i = 1; i < segments.size(); ++i) {
    if (segments[i] == head_position) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Get the head position of the snake
  Point head_position = snake.GetHeadPosition();
  
  // Get the food position
  Point food_position = food.GetPosition();
  
  // Check if snake head is at the same position as food
  return head_position == food_position;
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
    food.Generate(map.GetWidth(), map.GetHeight(), snake.GetSegments());
  }
  
  return is_running_;
}