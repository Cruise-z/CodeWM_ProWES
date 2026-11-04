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

Rules::Rules() : game_over_(false) {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake head position
  Point head = snake.GetHead();
  
  // Check if head is outside the map boundaries
  if (!map.IsWithinBounds(std::make_pair(head.x, head.y))) {
    return true;
  }
  
  // Check if head collides with any part of the snake body (excluding head)
  std::vector<Point> segments = snake.GetSegments();
  for (size_t i = 1; i < segments.size(); ++i) {  // Start from index 1 to skip head
    if (segments[i].x == head.x && segments[i].y == head.y) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  Point head = snake.GetHead();
  Point food_pos = food.GetPosition();
  
  return (head.x == food_pos.x && head.y == food_pos.y);
}

bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // Check for collisions
  if (CheckCollision(snake, map)) {
    game_over_ = true;
    return false;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake, food)) {
    snake.Grow();
    food.Generate(snake, Point(map.GetWidth(), map.GetHeight()));
  }
  
  // Game continues
  return !game_over_;
}