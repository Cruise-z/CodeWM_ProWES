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
#include <iostream>
#include <vector>

namespace snake_game {

Map::Map() : width_(kDefaultWidth), height_(kDefaultHeight) {}

void Map::Draw() const {
  // Create a simple grid representation for visualization
  // In a real implementation, this could use a more sophisticated rendering system
  for (int y = 0; y < height_; ++y) {
    for (int x = 0; x < width_; ++x) {
      // Print borders
      if (x == 0 || x == width_ - 1 || y == 0 || y == height_ - 1) {
        std::cout << "#";
      } else {
        // Empty space inside the border
        std::cout << " ";
      }
    }
    std::cout << "\n";
  }
}

int Map::GetWidth() const {
  return width_;
}

int Map::GetHeight() const {
  return height_;
}

bool Map::IsWithinBounds(const std::pair<int, int>& position) const {
  const auto& [x, y] = position;
  return (x >= 0 && x < width_ && y >= 0 && y < height_);
}

bool Map::IsValidFoodPosition(
    const std::pair<int, int>& position,
    const std::vector<std::pair<int, int>>& snake_segments) const {
  // Check if position is within bounds
  if (!IsWithinBounds(position)) {
    return false;
  }

  // Check if position overlaps with any snake segment
  for (const auto& segment : snake_segments) {
    if (segment == position) {
      return false;
    }
  }

  return true;
}

}  // namespace snake_game