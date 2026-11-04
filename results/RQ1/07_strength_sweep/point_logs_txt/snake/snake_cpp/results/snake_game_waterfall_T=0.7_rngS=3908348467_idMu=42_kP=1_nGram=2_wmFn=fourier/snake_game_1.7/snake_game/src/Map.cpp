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

Map::Map(size_t width, size_t height)
    : width_(width), height_(height) {}

void Map::Draw() const {
  // Create a simple grid representation for demonstration
  // In a real implementation, this might draw to a terminal or render to a window
  std::cout << "Map dimensions: " << width_ << "x" << height_ << std::endl;
  // For now, just print a simple grid outline
  for (size_t i = 0; i < height_; ++i) {
    for (size_t j = 0; j < width_; ++j) {
      // Print border or empty space
      if (i == 0 || i == height_ - 1 || j == 0 || j == width_ - 1) {
        std::cout << "#";
      } else {
        std::cout << " ";
      }
    }
    std::cout << std::endl;
  }
}

size_t Map::GetWidth() const {
  return width_;
}

size_t Map::GetHeight() const {
  return height_;
}

bool Map::IsWithinBoundaries(const std::pair<int, int>& position) const {
  return (position.first >= 0 && position.first < static_cast<int>(width_) &&
          position.second >= 0 && position.second < static_cast<int>(height_));
}