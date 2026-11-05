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

Rules::Rules() {
  // Default constructor - no initialization needed for current implementation
}

bool Rules::CheckCollision(
    const std::vector<std::pair<int, int>>& snake_positions,
    int map_width,
    int map_height,
    const std::pair<int, int>& optional_new_head_position) const {
  // If no snake positions provided, no collision
  if (snake_positions.empty()) {
    return false;
  }

  // Get the head position (first element)
  std::pair<int, int> head_position = snake_positions[0];

  // If optional new head position is provided, use it instead of calculating
  if (optional_new_head_position.first != -1 || optional_new_head_position.second != -1) {
    head_position = optional_new_head_position;
  }

  // Check boundary collision
  if (head_position.first < 0 || head_position.first >= map_width ||
      head_position.second < 0 || head_position.second >= map_height) {
    return true;
  }

  // Check self collision (skip the head when comparing)
  for (size_t i = 1; i < snake_positions.size(); ++i) {
    if (snake_positions[i] == head_position) {
      return true;
    }
  }

  return false;
}

bool Rules::CheckFoodConsumption(
    const std::vector<std::pair<int, int>>& snake_positions,
    const std::pair<int, int>& food_position) const {
  // If no snake positions, no consumption
  if (snake_positions.empty()) {
    return false;
  }

  // Check if snake head position matches food position
  return snake_positions[0] == food_position;
}

bool Rules::UpdateGameState(
    const std::vector<std::pair<int, int>>& snake_positions,
    const std::pair<int, int>& food_position,
    int map_width,
    int map_height,
    int& score,
    bool& game_over) const {
  // Check for collisions
  if (CheckCollision(snake_positions, map_width, map_height)) {
    game_over = true;
    return true;
  }

  // Check for food consumption
  if (CheckFoodConsumption(snake_positions, food_position)) {
    // In a more complex implementation, this would trigger snake growth
    // For now, we just update score
    score += 10;
    return true;
  }

  return false;
}