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
  // Check if snake head hits boundaries
  auto head = snake_positions.front();
  if (head.first < 0 || head.first >= map_width ||
      head.second < 0 || head.second >= map_height) {
    return true;
  }

  // Check if snake head collides with any body segment
  // Skip the head itself when checking for collisions with body
  for (size_t i = 1; i < snake_positions.size(); ++i) {
    if (head == snake_positions[i]) {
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
  // In a real implementation, this might check for win conditions,
  // update score, etc. For now, we just return true to continue the game.
  // This function could be expanded to handle:
  // - Win condition (e.g., snake fills the entire map)
  // - Score tracking
  // - Difficulty progression
  // - Time-based events
  
  // Basic collision check - if snake collided, game should end
  if (CheckCollision(snake_positions, map_width, map_height)) {
    return false;
  }
  
  // Food consumption check - if food was consumed, snake grows
  // Note: The actual growth happens in the Game class, this just
  // determines whether the snake should grow
  if (CheckFoodConsumption(snake_positions.front(), food_position)) {
    // In a more complex implementation, we might:
    // - Increase score
    // - Increase speed
    // - Trigger visual effects
    // For now, we just continue the game
  }
  
  return true;
}