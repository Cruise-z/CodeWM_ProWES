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
#include <stdexcept>

Rules::Rules()
    : is_running_(true) {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Check if snake head is out of bounds
  Point head = snake.GetHeadPosition();
  if (!map.IsWithinBounds(head)) {
    return true;
  }

  // Check if snake head collides with any body segment
  std::vector<Point> segments = snake.GetPositions();
  // Skip the head (first element) since we're checking for collision with body
  segments.erase(segments.begin());
  
  for (const auto& segment : segments) {
    if (segment == head) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  if (food.IsConsumed()) {
    return false;
  }
  
  Point head = snake.GetHeadPosition();
  Point food_pos = food.GetPosition();
  
  return head == food_pos;
}

bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // Check for collisions
  if (CheckCollision(snake, map)) {
    is_running_ = false;
    return false;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake, food)) {
    // Consume the food
    food.Consume();
    
    // Make snake grow
    snake.Grow();
    
    // Generate new food
    food.Generate(snake, map);
  }
  
  // In a real game, we would also handle input and update snake position here
  // For this minimal implementation, we just return the current state
  
  return is_running_;
}