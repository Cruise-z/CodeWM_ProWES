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

Rules::Rules() : moves_without_food_(0) {
  // Initialize rules engine with default settings
}

bool Rules::check_collision(
    const std::vector<std::pair<int, int>>& snake_segments,
    const std::pair<int, int>& head_position,
    const std::pair<int, int>& map_bounds) const {
  // Check boundary collision
  if (head_position.first < 0 || head_position.first >= map_bounds.first ||
      head_position.second < 0 || head_position.second >= map_bounds.second) {
    return true;
  }

  // Check self collision (skip the head when checking against body segments)
  // We compare against all segments except the head (which is the first element)
  for (size_t i = 1; i < snake_segments.size(); ++i) {
    if (snake_segments[i] == head_position) {
      return true;
    }
  }

  return false;
}

bool Rules::check_food_consumption(
    const std::pair<int, int>& snake_head_position,
    const std::pair<int, int>& food_position) const {
  // Check if snake head position matches food position
  return snake_head_position == food_position;
}

void Rules::update_game_state(
    Snake& snake,
    Food& food,
    const Map& map) {
  // Increment moves without food counter
  moves_without_food_++;
  
  // Reset counter if food was just consumed
  // Note: This requires checking if food was consumed in the game loop
  // For now, we just increment the counter in this function
  
  // Example: Game over condition if too many moves without food
  // if (moves_without_food_ > kMaxMovesWithoutFood) {
  //   // Handle game over logic
  // }
}