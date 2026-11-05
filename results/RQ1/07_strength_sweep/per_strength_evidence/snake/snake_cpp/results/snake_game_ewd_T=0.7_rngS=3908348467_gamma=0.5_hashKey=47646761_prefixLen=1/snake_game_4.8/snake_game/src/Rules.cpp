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
  // Default constructor - intentionally left empty
  // This class is stateless, so no member variables are needed
}

bool Rules::CheckCollision(
    const std::vector<std::pair<int, int>>& snake_positions,
    int map_width,
    int map_height,
    const std::pair<int, int>& optional_new_head_position) const {
  // If no new head position is provided, use the current head position
  std::pair<int, int> head_position = optional_new_head_position.first == -1 
      ? snake_positions.front() 
      : optional_new_head_position;
  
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
  // Food is consumed if snake head position matches food position
  return snake_positions.front() == food_position;
}

void Rules::UpdateGameState(
    const std::vector<std::pair<int, int>>& snake_positions,
    const std::pair<int, int>& food_position,
    int map_width,
    int map_height,
    int& score,
    bool& game_over,
    bool& food_consumed) const {
  
  // Check for collisions
  if (CheckCollision(snake_positions, map_width, map_height)) {
    game_over = true;
    return;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake_positions, food_position)) {
    food_consumed = true;
    score += 10;
  }
}