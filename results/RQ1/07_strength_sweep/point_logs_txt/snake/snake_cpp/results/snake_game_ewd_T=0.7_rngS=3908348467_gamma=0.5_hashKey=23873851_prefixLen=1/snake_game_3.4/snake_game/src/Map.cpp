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

#include "Map.h"

namespace snake_game {

Map::Map()
    : min_boundary_({0, 0}),
      max_boundary_({19, 19}) {
}

void Map::set_boundaries(const Position& min_pos, const Position& max_pos) {
  min_boundary_ = min_pos;
  max_boundary_ = max_pos;
}

bool Map::check_collision(const Position& position) const {
  // Check if position is outside the boundaries
  return (position.first < min_boundary_.first ||
          position.first > max_boundary_.first ||
          position.second < min_boundary_.second ||
          position.second > max_boundary_.second);
}

void Map::draw() const {
  // Placeholder for rendering logic
  // In a real implementation, this would draw the map
  // For now, it's just a placeholder
}

}  // namespace snake_game