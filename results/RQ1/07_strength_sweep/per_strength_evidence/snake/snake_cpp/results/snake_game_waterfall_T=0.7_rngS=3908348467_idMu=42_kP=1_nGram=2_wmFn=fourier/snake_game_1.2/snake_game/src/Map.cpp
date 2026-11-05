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

Map::Map(int width, int height)
    : width_(width),
      height_(height) {
  // Ensure minimum map size
  if (width_ < 1) width_ = 1;
  if (height_ < 1) height_ = 1;
}

void Map::Draw() const {
  // Simple ASCII representation of the map
  // In a real implementation, this might be replaced with actual rendering
  for (int i = 0; i < height_; ++i) {
    for (int j = 0; j < width_; ++j) {
      // Print border or empty space
      if (i == 0 || i == height_ - 1 || j == 0 || j == width_ - 1) {
        std::cout << "#";
      } else {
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

bool Map::IsValidPosition(int x, int y) const {
  return (x >= 0 && x < width_ && y >= 0 && y < height_);
}