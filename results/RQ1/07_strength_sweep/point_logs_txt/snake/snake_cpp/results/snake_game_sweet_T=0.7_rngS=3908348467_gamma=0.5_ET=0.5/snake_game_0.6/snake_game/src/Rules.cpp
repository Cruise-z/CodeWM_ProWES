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
  auto head_position = snake.GetPosition().front();
  
  // Check if head is outside map boundaries
  if (!map.IsWithinBounds(head_position.first, head_position.second)) {
    return true;
  }
  
  // Check if snake collides with itself (head hits any body segment)
  auto positions = snake.GetPosition();
  // Skip the head when checking for self-collision
  auto body_segments = std::vector<std::pair<int, int>>(positions.begin() + 1, positions.end());
  
  // Check if head position matches any body segment
  return std::find(body_segments.begin(), body_segments.end(), head_position) != body_segments.end();
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // If no food is present, no consumption can occur
  if (!food.IsPresent()) {
    return false;
  }
  
  // Get snake head position
  auto head_position = snake.GetPosition().front();
  
  // Get food position
  auto food_position = food.Generate(); // This will return the last generated position
  
  // Check if they match
  return head_position == food_position;
}

void Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) {
  // Increment move count
  move_count_++;
  
  // In a more complex game, this could handle scoring, level progression, etc.
  // For now, we just increment the move counter
}