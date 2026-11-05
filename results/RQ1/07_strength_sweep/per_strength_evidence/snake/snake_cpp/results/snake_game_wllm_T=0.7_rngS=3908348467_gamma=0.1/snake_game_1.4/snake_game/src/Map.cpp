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
  // Ensure minimum dimensions
  if (width_ < 1) width_ = 1;
  if (height_ < 1) height_ = 1;
}

void Map::Draw() const {
  // Placeholder implementation for drawing the map
  // In a real implementation, this might render the map to console or graphics
  std::cout << "Drawing map of size " << width_ << "x" << height_ << "\n";
}

int Map::GetWidth() const {
  return width_;
}

int Map::GetHeight() const {
  return height_;
}

bool Map::IsWithinBounds(int x, int y) const {
  return (x >= 0 && x < width_ && y >= 0 && y < height_);
}

bool Map::IsValidPosition(int x, int y, 
                         const std::vector<std::pair<int, int>>& snake_positions) const {
  // First check if position is within bounds
  if (!IsWithinBounds(x, y)) {
    return false;
  }
  
  // Then check if position is occupied by snake
  for (const auto& segment : snake_positions) {
    if (segment.first == x && segment.second == y) {
      return false;
    }
  }
  
  return true;
}