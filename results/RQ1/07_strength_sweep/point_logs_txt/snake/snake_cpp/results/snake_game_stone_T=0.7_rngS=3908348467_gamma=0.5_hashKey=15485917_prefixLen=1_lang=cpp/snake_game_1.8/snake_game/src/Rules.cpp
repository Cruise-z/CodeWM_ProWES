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
    : game_over_(false) {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  if (snake.GetLength() == 0) {
    return false;
  }

  // Get the snake's head position
  Point head = snake.GetHead();
  
  // Check if head is outside the map boundaries
  if (!map.IsWithinBounds(head)) {
    return true;
  }
  
  // Check if head collides with any body segment (excluding the head itself)
  std::vector<Point> body = snake.GetBody();
  // Skip the first element (head) when checking for collisions with body
  auto body_segments = std::vector<Point>(body.begin() + 1, body.end());
  
  for (const auto& segment : body_segments) {
    if (segment.x == head.x && segment.y == head.y) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  if (snake.GetLength() == 0) {
    return false;
  }
  
  // Get the snake's head position
  Point head = snake.GetHead();
  
  // Get the food position
  Point food_pos = food.GetPosition();
  
  // Check if head position matches food position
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
    // Grow the snake
    snake.Grow();
    
    // Mark food as consumed
    // Note: The actual consumption logic is handled in the Game class
    // This method just checks if consumption happened
    
    // Generate new food at a different location
    food.Generate(snake, Point(map.GetWidth(), map.GetHeight()));
  }
  
  // If no collisions or game over condition, continue
  return !game_over_;
}