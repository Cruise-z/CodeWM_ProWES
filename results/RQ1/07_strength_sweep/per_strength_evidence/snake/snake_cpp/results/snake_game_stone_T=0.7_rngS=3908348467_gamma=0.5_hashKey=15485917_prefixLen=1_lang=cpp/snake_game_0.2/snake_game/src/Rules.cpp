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
  // Get the head position
  Point head = snake.GetHeadPosition();
  
  // Check if head is outside map boundaries
  if (!map_.IsValidPosition(head)) {
    return true;
  }
  
  // Check if head collides with any body segment (excluding head itself)
  std::vector<Point> body_segments = snake.GetBodySegments();
  // Remove the head from body segments for collision check
  if (body_segments.size() > 1) {
    body_segments.erase(body_segments.begin());
    if (std::find(body_segments.begin(), body_segments.end(), head) != body_segments.end()) {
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
  
  // Get the head position of the snake
  Point head = snake.GetHeadPosition();
  
  // Get the food position
  Point food_pos = food.GetPosition();
  
  // Check if snake head position matches food position
  return (head == food_pos);
}

bool Rules::UpdateGameState(Snake& snake, Food& food) const {
  // Check for collisions
  if (CheckCollision(snake)) {
    return false; // Game over due to collision
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake, food)) {
    snake.Grow(); // Grow the snake
    food.Consume(); // Mark food as consumed
  }
  
  // Game continues
  return true;
}