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
  Point head = snake.GetHead();
  
  // Check if the head collides with any part of the snake's body
  // (excluding the head itself)
  auto segments = snake.GetSegments();
  segments.erase(segments.begin()); // Remove head from segments to check for collision with body
  
  bool collision_with_body = std::any_of(
      segments.begin(),
      segments.end(),
      [&head](const Point& segment) {
        return segment.x == head.x && segment.y == head.y;
      });
  
  // Check if the head collides with the map boundaries
  bool collision_with_boundaries = !map_.IsWithinBounds(head);
  
  // Return true if either collision occurred
  return collision_with_body || collision_with_boundaries;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Get the snake's head position
  Point head = snake.GetHead();
  
  // Get the food position
  Point food_pos = food.GetPosition();
  
  // Check if the snake's head is at the same position as the food
  return head.x == food_pos.x && head.y == food_pos.y;
}

uint32_t Rules::UpdateGameState(Snake& snake, Food& food, uint32_t score) const {
  // Check if food was consumed
  if (CheckFoodConsumption(snake, food)) {
    // Grow the snake
    snake.Grow();
    
    // Mark food as consumed
    food.Consume();
    
    // Generate new food
    food.Generate(snake);
    
    // Increase score
    score += 10;
  }
  
  return score;
}