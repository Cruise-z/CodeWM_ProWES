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
  if (width <= 0 || height <= 0) {
    throw std::invalid_argument("Map dimensions must be positive");
  }
}

void Map::Draw() const {
  // Placeholder for drawing logic
  // In a real implementation, this would render the map
  std::cout << "Drawing map of size " << width_ << "x" << height_ << std::endl;
}

int Map::GetWidth() const {
  return width_;
}

int Map::GetHeight() const {
  return height_;
}

bool Map::IsWithinBounds(const Point& point) const {
  return (point.x >= 0 && point.x < width_ && point.y >= 0 && point.y < height_);
}

bool Map::IsOccupiedBySnake(const Point& point, 
                           const std::vector<Point>& snake_segments) const {
  for (const auto& segment : snake_segments) {
    if (segment.x == point.x && segment.y == point.y) {
      return true;
    }
  }
  return false;
}