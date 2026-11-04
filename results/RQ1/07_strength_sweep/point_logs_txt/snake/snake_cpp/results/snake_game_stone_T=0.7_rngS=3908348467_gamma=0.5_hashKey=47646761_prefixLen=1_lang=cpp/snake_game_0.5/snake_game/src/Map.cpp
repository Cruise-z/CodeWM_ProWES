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
  // Validate dimensions
  if (width_ == 0 || height_ == 0) {
    throw std::invalid_argument("Map dimensions must be greater than zero");
  }
}

void Map::Draw() const {
  // Create a simple grid representation for demonstration
  // In a real implementation, this might draw to a console or render to a window
  std::cout << "Drawing map of size " << width_ << "x" << height_ << "\n";
  
  // For demonstration, print a simple grid
  for (uint32_t y = 0; y < height_; ++y) {
    for (uint32_t x = 0; x < width_; ++x) {
      // Print a border around the edges
      if (x == 0 || y == 0 || x == width_ - 1 || y == height_ - 1) {
        std::cout << "#";
      } else {
        std::cout << ".";
      }
    }
    std::cout << "\n";
  }
  std::cout << "\n";
}

uint32_t Map::GetWidth() const {
  return width_;
}

uint32_t Map::GetHeight() const {
  return height_;
}

bool Map::IsWithinBounds(const Point& point) const {
  return (point.x >= 0 && point.x < static_cast<int32_t>(width_) &&
          point.y >= 0 && point.y < static_cast<int32_t>(height_));
}