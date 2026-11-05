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

Map::Map(uint32_t width, uint32_t height)
    : width_(width),
      height_(height) {
}

void Map::Draw() const {
  // Create a simple grid representation
  for (uint32_t y = 0; y < height_; ++y) {
    for (uint32_t x = 0; x < width_; ++x) {
      Position pos{x, y};
      // Simple border representation
      if (x == 0 || y == 0 || x == width_ - 1 || y == height_ - 1) {
        std::cout << "#";
      } else {
        std::cout << " ";
      }
    }
    std::cout << "\n";
  }
}

uint32_t Map::GetWidth() const {
  return width_;
}

uint32_t Map::GetHeight() const {
  return height_;
}

bool Map::IsValidPosition(const Position& position) const {
  return position.x >= 0 && position.x < static_cast<int32_t>(width_) &&
         position.y >= 0 && position.y < static_cast<int32_t>(height_);
}