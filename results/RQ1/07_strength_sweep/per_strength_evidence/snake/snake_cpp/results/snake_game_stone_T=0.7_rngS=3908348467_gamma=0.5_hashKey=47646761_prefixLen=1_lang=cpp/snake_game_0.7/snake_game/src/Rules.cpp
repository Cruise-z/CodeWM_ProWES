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
  
  // Check if head collides with any body segment (excluding the head itself)
  auto segments = snake.GetSegments();
  // Skip the first element (head) when checking for collisions
  auto body_segments = std::vector<Point>(segments.begin() + 1, segments.end());
  
  // Check if head position matches any body segment
  bool self_collision = std::any_of(
      body_segments.begin(),
      body_segments.end(),
      [&head](const Point& segment) {
        return segment.x == head.x && segment.y == head.y;
      });
  
  // Check if head is outside map bounds
  bool boundary_collision = !map_.IsWithinBounds(head);
  
  // Return true if either collision occurred
  return self_collision || boundary_collision;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Get the snake's head position
  Point head = snake.GetHead();
  
  // Get the food position
  Point food_pos = food.GetPosition();
  
  // Check if snake head is at the same position as food
  return (head.x == food_pos.x && head.y == food_pos.y);
}

bool Rules::UpdateGameState(Snake& snake, Food& food, uint32_t& score) {
  // Check for collisions
  if (CheckCollision(snake)) {
    return false; // Game over on collision
  }
  
  // Check if food was consumed
  if (CheckFoodConsumption(snake, food)) {
    // Increase score
    score++;
    
    // Food is consumed, so mark it as such
    food.Consume();
    
    // Snake grows
    snake.Grow();
    
    // Generate new food
    food.Generate(snake);
  }
  
  return true; // Game continues
}