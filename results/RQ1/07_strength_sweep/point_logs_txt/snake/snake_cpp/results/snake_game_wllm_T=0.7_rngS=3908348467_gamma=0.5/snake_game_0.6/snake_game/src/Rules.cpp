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

Rules::Rules() : move_count_(0) {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  const auto& snake_position = snake.GetPosition();
  if (snake_position.empty()) {
    return false;
  }
  
  auto head = snake_position.front();
  
  // Check if head is outside map boundaries
  if (!map.IsWithinBounds(head.first, head.second)) {
    return true;
  }
  
  // Check if snake collides with itself (head hits any body segment)
  // Skip the head when comparing against body segments
  for (size_t i = 1; i < snake_position.size(); ++i) {
    if (snake_position[i] == head) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // If no food is present, no consumption can occur
  if (!food.IsPresent()) {
    return false;
  }
  
  // Get the snake's head position
  const auto& snake_position = snake.GetPosition();
  if (snake_position.empty()) {
    return false;
  }
  
  auto head = snake_position.front();
  auto food_pos = food.Generate(); // This gets the current food position
  
  // Check if snake head occupies the same position as food
  return head == food_pos;
}

void Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) {
  // Increment move counter
  move_count_++;
  
  // Check if maximum moves reached (for demo purposes)
  if (move_count_ >= kMaxMoves) {
    // In a real game, this might trigger a game over condition
    // For now, we just increment the counter
  }
}