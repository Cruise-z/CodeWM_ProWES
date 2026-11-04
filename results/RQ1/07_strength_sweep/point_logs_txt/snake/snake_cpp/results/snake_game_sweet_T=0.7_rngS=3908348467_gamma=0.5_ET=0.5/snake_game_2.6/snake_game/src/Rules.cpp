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

Rules::Rules() {}

bool Rules::check_collision(
    const std::vector<std::pair<int, int>>& snake_positions,
    int map_width,
    int map_height) const {
  // Check if snake head hits boundaries
  auto head = snake_positions.front();
  if (head.first < 0 || head.first >= map_width ||
      head.second < 0 || head.second >= map_height) {
    return true;
  }

  // Check if snake head collides with its own body
  // Skip the head (index 0) as it's always at the front
  for (size_t i = 1; i < snake_positions.size(); ++i) {
    if (snake_positions[i] == head) {
      return true;
    }
  }

  return false;
}

bool Rules::check_food_consumption(
    const std::vector<std::pair<int, int>>& snake_positions,
    std::pair<int, int> food_position) const {
  // Check if the snake head position matches the food position
  return snake_positions.front() == food_position;
}

void Rules::update_game_state(
    Snake& snake,
    Food& food,
    int map_width,
    int map_height) const {
  // This method is primarily responsible for checking game conditions
  // and updating the game state accordingly.
  // For now, it just checks for collisions and food consumption.
  // More complex game logic could be added here.
}