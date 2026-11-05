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
    : score_(0) {
}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  Point head_position = snake.GetHeadPosition();
  
  // Check if head is outside map boundaries
  if (!map.IsWithinBounds(head_position)) {
    return true;
  }
  
  // Check if head collides with any part of the snake's body
  std::vector<Point> segments = snake.GetSegments();
  // Skip the first segment (head) when checking for collisions with body
  for (size_t i = 1; i < segments.size(); ++i) {
    if (segments[i].first == head_position.first && 
        segments[i].second == head_position.second) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  Point snake_head = snake.GetHeadPosition();
  Point food_position = food.GetPosition();
  
  return (snake_head.first == food_position.first && 
          snake_head.second == food_position.second);
}

bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map, int& score) const {
  // Check for collisions
  if (CheckCollision(snake, map)) {
    return false; // Game over
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake, food)) {
    // Increase score
    score += 10;
    
    // Grow the snake
    snake.Grow();
    
    // Generate new food
    food.Generate(map.GetWidth(), map.GetHeight(), snake.GetSegments());
  }
  
  return true; // Game continues
}