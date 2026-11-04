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

Map::Map(int32_t width, int32_t height)
    : width_(width),
      height_(height) {
  // Initialize the grid with empty spaces
  grid_.resize(height_, std::vector<char>(width_, ' '));
}

void Map::Draw() const {
  // Draw top border
  for (int32_t i = 0; i < width_ + 2; ++i) {
    std::cout << '#';
  }
  std::cout << std::endl;
  
  // Draw map content
  for (int32_t y = 0; y < height_; ++y) {
    std::cout << '#';  // Left border
    for (int32_t x = 0; x < width_; ++x) {
      std::cout << grid_[y][x];
    }
    std::cout << '#' << std::endl;  // Right border
  }
  
  // Draw bottom border
  for (int32_t i = 0; i < width_ + 2; ++i) {
    std::cout << '#';
  }
  std::cout << std::endl;
}

bool Map::IsWithinBounds(const Point& point) const {
  return (point.x >= 0 && point.x < width_ && point.y >= 0 && point.y < height_);
}

int32_t Map::GetWidth() const {
  return width_;
}

int32_t Map::GetHeight() const {
  return height_;
}