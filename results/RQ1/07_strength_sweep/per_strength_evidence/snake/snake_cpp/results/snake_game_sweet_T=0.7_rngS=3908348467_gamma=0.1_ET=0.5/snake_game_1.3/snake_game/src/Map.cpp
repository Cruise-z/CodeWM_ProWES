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
  // Ensure map dimensions are valid
  if (width_ <= 0 || height_ <= 0) {
    throw std::invalid_argument("Map dimensions must be positive");
  }
}

int32_t Map::GetWidth() const {
  return width_;
}

int32_t Map::GetHeight() const {
  return height_;
}

bool Map::IsWithinBounds(const Point& point) const {
  return (point.x >= 0 && point.x < width_ && point.y >= 0 && point.y < height_);
}

void Map::Draw() const {
  // Placeholder for rendering logic
  // In a real implementation, this would draw the map to console or graphics
  std::cout << "Drawing map of size " << width_ << "x" << height_ << std::endl;
}