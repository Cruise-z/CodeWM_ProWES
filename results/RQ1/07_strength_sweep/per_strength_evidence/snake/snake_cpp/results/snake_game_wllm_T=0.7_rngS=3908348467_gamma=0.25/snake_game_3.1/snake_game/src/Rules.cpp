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

Rules::Rules() : move_count_(0) {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the head position
  Position head = snake.GetHeadPosition();
  
  // Check if head is out of bounds
  if (!map.IsWithinBounds(head)) {
    return true;
  }
  
  // Check if head collides with body (skip the head itself)
  for (size_t i = 1; i < snake.segments_.size(); ++i) {
    if (snake.segments_[i] == head) {
      return true;
    }
  }
  
  // Check if max moves exceeded
  if (move_count_ >= kMaxMoves) {
    return true;
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // If food is already consumed, return false
  if (food.IsConsumed()) {
    return false;
  }
  
  // Get the head position and food position
  Position head = snake.GetHeadPosition();
  Position food_pos = food.GetPosition();
  
  // Check if they are at the same position
  return head == food_pos;
}

void Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // Increment move count
  move_count_++;
  
  // Reset food if consumed
  if (food.IsConsumed()) {
    food.Generate(snake, map);
  }
}