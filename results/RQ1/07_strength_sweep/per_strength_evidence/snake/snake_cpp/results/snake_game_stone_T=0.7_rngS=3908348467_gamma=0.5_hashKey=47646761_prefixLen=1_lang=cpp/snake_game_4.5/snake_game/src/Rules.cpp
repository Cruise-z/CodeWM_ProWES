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

Rules::Rules() : game_state_(GameState::RUNNING) {}

bool Rules::CheckCollision(const Position& head_position,
                          const std::vector<Position>& body_positions,
                          const Map& map) const {
  // Check wall collision
  if (!map.IsValidPosition(head_position)) {
    return true;
  }
  
  // Check self collision (skip the head when checking against body)
  for (size_t i = 1; i < body_positions.size(); ++i) {
    if (body_positions[i] == head_position) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Position& head_position,
                                const Position& food_position) const {
  return head_position == food_position;
}

GameState Rules::UpdateGameState(const Position& head_position,
                                const std::vector<Position>& body_positions,
                                const Position& food_position,
                                const Map& map) const {
  // Check for collision
  if (CheckCollision(head_position, body_positions, map)) {
    return GameState::GAME_OVER;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(head_position, food_position)) {
    // In a more complex implementation, this might trigger score updates
    // or other side effects, but for now we just return the current state
  }
  
  return GameState::RUNNING;
}