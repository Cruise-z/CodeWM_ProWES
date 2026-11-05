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
    : kDefaultWidth(20),
      kDefaultHeight(20) {}

void Map::Draw() const {
  // Placeholder implementation for map drawing
  // In a real implementation, this might render the map to console or graphics
}

int Map::GetWidth() const {
  return kDefaultWidth;
}

int Map::GetHeight() const {
  return kDefaultHeight;
}

bool Map::IsWithinBounds(const std::pair<int, int>& position) const {
  return (position.first >= 0 && position.first < kDefaultHeight &&
          position.second >= 0 && position.second < kDefaultWidth);
}

bool Map::IsCollision(const std::pair<int, int>& position) const {
  return !IsWithinBounds(position);
}

}  // namespace snake_game