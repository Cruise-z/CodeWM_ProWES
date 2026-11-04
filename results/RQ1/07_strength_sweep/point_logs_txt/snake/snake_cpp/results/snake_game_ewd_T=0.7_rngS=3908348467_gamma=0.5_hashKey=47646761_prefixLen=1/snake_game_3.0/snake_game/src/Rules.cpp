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
  // Constructor intentionally left empty
}

bool Rules::CheckCollision(
    const std::pair<int, int>& position,
    const std::vector<std::pair<int, int>>& snake_positions) const {
  // Check boundary collision
  if (position.first < 0 || position.first >= kMapWidth ||
      position.second < 0 || position.second >= kMapHeight) {
    return true;
  }

  // Check self collision (excluding the tail since it will move)
  // We iterate through all positions except the last one (tail)
  for (size_t i = 0; i < snake_positions.size() - 1; ++i) {
    if (position == snake_positions[i]) {
      return true;
    }
  }

  return false;
}

bool Rules::CheckFoodConsumption(
    const std::pair<int, int>& snake_head,
    const std::pair<int, int>& food_position) const {
  return snake_head == food_position;
}

void Rules::UpdateGameState(
    const std::vector<std::pair<int, int>>& snake_positions,
    const std::pair<int, int>& food_position,
    int& score,
    bool& game_over) const {
  // In a more complex implementation, this could handle:
  // - Increasing score
  // - Updating game speed
  // - Checking win conditions
  // For now, we just pass through parameters
  
  // This method could be expanded to include additional game state updates
  // such as increasing difficulty, checking for win conditions, etc.
}