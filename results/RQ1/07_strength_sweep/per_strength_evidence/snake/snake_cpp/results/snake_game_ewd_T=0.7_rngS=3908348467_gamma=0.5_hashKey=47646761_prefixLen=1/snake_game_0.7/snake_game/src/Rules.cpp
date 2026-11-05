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

Rules::Rules() : is_running_(true) {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  Point head = snake.GetHead();
  
  // Check if head is outside the map boundaries
  if (!map.IsWithinBounds(head)) {
    return true;
  }
  
  // Check if head collides with any part of the snake's body
  // (excluding the head itself)
  std::vector<Point> segments = snake.GetSegments();
  segments.erase(segments.begin());  // Remove head from consideration
  
  return std::find(segments.begin(), segments.end(), head) != segments.end();
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  Point snake_head = snake.GetHead();
  Point food_position = food.GetPosition();
  
  return snake_head.x == food_position.x && snake_head.y == food_position.y;
}

bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map, int32_t& score) {
  // Check for collisions
  if (CheckCollision(snake, map)) {
    is_running_ = false;
    return false;
  }
  
  // Check if food was consumed
  if (CheckFoodConsumption(snake, food)) {
    // Grow the snake
    snake.Grow();
    
    // Increase score
    score++;
    
    // Generate new food
    food.Generate(snake);
  } else {
    // If no food was consumed, remove the tail to maintain snake length
    // This is handled by removing the last segment in the game loop
    // For now, we just let the snake maintain its current size
  }
  
  return is_running_;
}