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

Rules::Rules(const Map& map)
    : map_(map) {}

bool Rules::CheckCollision(const Snake& snake) const {
  // Get the snake's head position
  auto head_position = snake.GetPosition();
  
  // Check if head collides with map boundaries
  if (!map_.IsWithinBounds(head_position)) {
    return true;
  }
  
  // Check if head collides with body (excluding the head itself)
  auto body = snake.GetBody();
  // Skip the first element (head) when checking for collision with body
  auto body_segments = std::vector<std::pair<int, int>>(body.begin() + 1, body.end());
  
  // Check if head position matches any body segment
  return std::find(body_segments.begin(), body_segments.end(), head_position) != body_segments.end();
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // If food is already consumed, it cannot be consumed again
  if (food.IsConsumed()) {
    return false;
  }
  
  // Get the snake's head position
  auto head_position = snake.GetPosition();
  
  // Get the food's position
  auto food_position = food.GetPosition();
  
  // Check if snake head is at the same position as food
  return head_position == food_position;
}

void Rules::UpdateGameState(Snake& snake, Food& food, int& score) const {
  // Check if food is consumed
  if (CheckFoodConsumption(snake, food)) {
    // Grow the snake
    snake.Grow();
    
    // Consume the food
    food.Consume();
    
    // Increase score
    score++;
  }
}