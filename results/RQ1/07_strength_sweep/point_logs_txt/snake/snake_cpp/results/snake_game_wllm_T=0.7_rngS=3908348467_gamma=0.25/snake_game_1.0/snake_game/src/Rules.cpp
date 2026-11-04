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
    : move_count_(0) {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Check if snake head is out of bounds
  Point head = snake.GetHeadPosition();
  if (!map.IsWithinBounds(head)) {
    return true;
  }

  // Check if snake collides with itself
  // We skip the head since it's allowed to be at the same position as the head
  std::vector<Point> positions = snake.GetPositions();
  for (size_t i = 1; i < positions.size(); ++i) {
    if (positions[i] == head) {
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
  // Increment move count
  move_count_++;
  
  // Check for collisions
  if (CheckCollision(snake, map)) {
    return false; // Game over due to collision
  }
  
  // Check if food was consumed
  if (CheckFoodConsumption(snake, food)) {
    // Grow the snake
    snake.Grow();
    
    // Consume the food
    food.Consume();
  }
  
  // Check if maximum moves reached (for demonstration purposes)
  if (move_count_ >= kMaxMoves) {
    return false; // Game over due to max moves
  }
  
  return true; // Continue game
}