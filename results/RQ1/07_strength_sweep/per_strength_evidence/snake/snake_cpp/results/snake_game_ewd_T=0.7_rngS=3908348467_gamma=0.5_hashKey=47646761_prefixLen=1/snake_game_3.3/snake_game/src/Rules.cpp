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

Rules::Rules() = default;

bool Rules::CheckCollision(
    const std::vector<std::pair<int, int>>& snake_positions,
    int map_width,
    int map_height) const {
  if (snake_positions.empty()) {
    return false;
  }

  const auto head = snake_positions.front();
  
  // Check boundary collision
  if (head.first < 0 || head.first >= map_width ||
      head.second < 0 || head.second >= map_height) {
    return true;
  }
  
  // Check self collision (skip the head)
  for (size_t i = 1; i < snake_positions.size(); ++i) {
    if (snake_positions[i] == head) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(
    const std::pair<int, int>& snake_head_position,
    const std::pair<int, int>& food_position) const {
  return snake_head_position == food_position;
}

bool Rules::UpdateGameState(
    std::vector<std::pair<int, int>>& snake_positions,
    std::pair<int, int>& food_position,
    int map_width,
    int map_height) const {
  // In a more complex game, this might handle scoring, level progression, etc.
  // For now, it just checks if the game should continue based on collisions
  return !CheckCollision(snake_positions, map_width, map_height);
}