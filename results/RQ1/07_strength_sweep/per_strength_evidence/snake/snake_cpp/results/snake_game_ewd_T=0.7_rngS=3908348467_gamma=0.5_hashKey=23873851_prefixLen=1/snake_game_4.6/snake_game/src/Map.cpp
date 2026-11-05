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

namespace snake_game {

Map::Map()
    : width_(kDefaultWidth),
      height_(kDefaultHeight) {}

void Map::Draw() const {
  // Simple ASCII representation of the map
  // Top border
  for (int i = 0; i < width_ + 2; ++i) {
    std::cout << "-";
  }
  std::cout << "\n";

  // Map content with left and right borders
  for (int row = 0; row < height_; ++row) {
    std::cout << "|";  // Left border
    for (int col = 0; col < width_; ++col) {
      std::cout << " ";  // Empty space for now
    }
    std::cout << "|\n";  // Right border
  }

  // Bottom border
  for (int i = 0; i < width_ + 2; ++i) {
    std::cout << "-";
  }
  std::cout << "\n";
}

int Map::GetWidth() const {
  return width_;
}

int Map::GetHeight() const {
  return height_;
}

bool Map::IsWithinBounds(int row, int col) const {
  return (row >= 0 && row < height_ && col >= 0 && col < width_);
}

}  // namespace snake_game