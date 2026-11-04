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
  auto head = snake.GetHeadPosition();
  
  // Check if head is outside map boundaries
  if (!map.IsValidPosition(head)) {
    return true;
  }
  
  // Check if head collides with any body segment (excluding head itself)
  const auto& positions = snake.GetPositions();
  // Start from index 1 to skip the head
  for (size_t i = 1; i < positions.size(); ++i) {
    if (positions[i] == head) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Check if snake head is at the same position as food
  return snake.GetHeadPosition() == food.GetPosition();
}

bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // Check for collisions
  if (CheckCollision(snake, map)) {
    is_running_ = false;
    return false;
  }
  
  // Check if food is consumed
  if (CheckFoodConsumption(snake, food)) {
    // Consume the food
    food.Consume();
    
    // Grow the snake
    snake.Grow();
    
    // Generate new food
    food.Generate(map.GetWidth() - 1, map.GetHeight() - 1);
  }
  
  // Move the snake forward
  // Note: In a real implementation, this might be called with a different direction
  // For now, we'll just move right as a placeholder
  snake.Move(Direction::RIGHT);
  
  return is_running_;
}