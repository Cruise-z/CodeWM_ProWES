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
  Point head_position = snake.GetPosition();
  
  // Check if head collides with map boundaries
  if (!map_.IsValidPosition(head_position)) {
    return true;
  }
  
  // Check if head collides with any body segment
  const std::vector<Point>& segments = snake.GetSegments();
  // Start from index 1 to skip the head itself
  for (size_t i = 1; i < segments.size(); ++i) {
    if (segments[i] == head_position) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Check if food is available
  if (!food.IsAvailable()) {
    return false;
  }
  
  // Get snake head position and food position
  Point snake_head = snake.GetPosition();
  Point food_position = food.GetPosition();
  
  // Check if they occupy the same position
  return snake_head == food_position;
}

bool Rules::UpdateGameState(Snake& snake, Food& food, int& score) const {
  // Check for collisions
  if (CheckCollision(snake)) {
    return false;  // Game over on collision
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake, food)) {
    // Consume the food
    food.Consume();
    
    // Grow the snake
    snake.Grow();
    
    // Increase score
    score++;
    
    // Generate new food
    food.Generate(map_);
  }
  
  // Game continues
  return true;
}