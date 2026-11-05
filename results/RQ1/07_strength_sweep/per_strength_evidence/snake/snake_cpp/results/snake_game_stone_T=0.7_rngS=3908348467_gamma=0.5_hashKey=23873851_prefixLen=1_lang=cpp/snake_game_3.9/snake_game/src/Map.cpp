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
  // Validate dimensions
  if (width_ <= 0 || height_ <= 0) {
    width_ = 20;
    height_ = 20;
  }
}

void Map::draw() const {
  // Simple ASCII representation of the map
  // In a real implementation, this might call a rendering system
  std::cout << "Map dimensions: " << width_ << "x" << height_ << std::endl;
  // Draw border
  for (int i = 0; i < width_ + 2; ++i) {
    std::cout << "#";
  }
  std::cout << std::endl;
  
  // Draw interior
  for (int y = 0; y < height_; ++y) {
    std::cout << "#";  // Left border
    for (int x = 0; x < width_; ++x) {
      std::cout << " ";  // Empty space
    }
    std::cout << "#" << std::endl;  // Right border
  }
  
  // Draw bottom border
  for (int i = 0; i < width_ + 2; ++i) {
    std::cout << "#";
  }
  std::cout << std::endl;
}

int Map::get_width() const {
  return width_;
}

int Map::get_height() const {
  return height_;
}

bool Map::is_within_bounds(const std::pair<int, int>& point) const {
  return (point.first >= 0 && point.first < width_ &&
          point.second >= 0 && point.second < height_);
}

bool Map::is_boundary(const std::pair<int, int>& point) const {
  return (point.first == 0 || point.first == width_ - 1 ||
          point.second == 0 || point.second == height_ - 1);
}