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
  
  // Check if head is out of bounds
  if (!map_.IsWithinBounds(head)) {
    return true;
  }
  
  // Check if head collides with any body segment (excluding the head itself)
  const std::vector<Point>& body = snake.GetBody();
  // Skip the first element (head) when checking for collisions with body
  auto head_it = body.begin();
  ++head_it; // Move to the first body segment
  
  for (auto it = head_it; it != body.end(); ++it) {
    if (head == *it) {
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
  
  // Get the head position of the snake
  Point head = snake.GetHeadPosition();
  
  // Get the food position
  Point food_pos = food.GetPosition();
  
  // Check if snake head and food are at the same position
  return head == food_pos;
}

void Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // Check for collisions
  if (CheckCollision(snake)) {
    // In a more complex game, this might trigger a game over state
    return;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake, food)) {
    // Grow the snake
    snake.Grow();
    
    // Consume the food
    food.Consume();
    
    // Generate new food
    food.Generate(map);
  }
}