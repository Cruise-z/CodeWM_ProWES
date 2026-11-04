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

Map::Map(int32_t width, int32_t height)
    : width_(width),
      height_(height) {
  // Ensure minimum map size
  if (width_ < 1) width_ = 1;
  if (height_ < 1) height_ = 1;
}

int32_t Map::GetWidth() const {
  return width_;
}

int32_t Map::GetHeight() const {
  return height_;
}

bool Map::IsValidPosition(const Point& position) const {
  return (position.x >= 0 && position.x < width_ &&
          position.y >= 0 && position.y < height_);
}

void Map::Draw() const {
  // Simple ASCII representation of the map
  // Top border
  for (int32_t i = 0; i < width_ + 2; ++i) {
    std::cout << "#";
  }
  std::cout << std::endl;
  
  // Map content with left and right borders
  for (int32_t y = 0; y < height_; ++y) {
    std::cout << "#";  // Left border
    for (int32_t x = 0; x < width_; ++x) {
      std::cout << " ";  // Empty space
    }
    std::cout << "#" << std::endl;  // Right border
  }
  
  // Bottom border
  for (int32_t i = 0; i < width_ + 2; ++i) {
    std::cout << "#";
  }
  std::cout << std::endl;
}