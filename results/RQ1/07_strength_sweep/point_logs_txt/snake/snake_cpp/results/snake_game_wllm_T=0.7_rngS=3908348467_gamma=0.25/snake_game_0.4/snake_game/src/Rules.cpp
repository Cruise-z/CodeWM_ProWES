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
    : move_count_(0) {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  auto head_position = snake.GetPosition().front();
  
  // Check if head is outside the map boundaries
  if (!map.IsWithinBounds(head_position.first, head_position.second)) {
    return true;
  }
  
  // Check if snake collides with itself
  // We skip the head when checking for self-collision
  auto positions = snake.GetPosition();
  for (size_t i = 1; i < positions.size(); ++i) {
    if (positions[i] == head_position) {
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
  auto head_position = snake.GetPosition().front();
  
  // Get food position
  auto food_position = food.IsPresent() ? food.IsPresent() : std::make_pair(-1, -1);
  
  // Check if snake head is at the same position as food
  return head_position == food_position;
}

void Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) {
  // Increment move count
  move_count_++;
  
  // Check if maximum moves reached (demo purpose)
  if (move_count_ > kMaxMoves) {
    // In a real implementation, this would trigger game over logic
    // For now, we just increment the counter
  }
}