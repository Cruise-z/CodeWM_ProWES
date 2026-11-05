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
  // Validate map dimensions
  if (width_ <= 0 || height_ <= 0) {
    // Default to reasonable values if invalid dimensions provided
    width_ = 20;
    height_ = 20;
  }
}

void Map::Draw() const {
  // Simple ASCII representation of the map
  // Top border
  std::cout << "+";
  for (int i = 0; i < width_; ++i) {
    std::cout << "-";
  }
  std::cout << "+\n";
  
  // Map content
  for (int y = 0; y < height_; ++y) {
    std::cout << "|";
    for (int x = 0; x < width_; ++x) {
      // This is a simplified drawing - in a real implementation,
      // this might draw the snake, food, etc.
      std::cout << " ";
    }
    std::cout << "|\n";
  }
  
  // Bottom border
  std::cout << "+";
  for (int i = 0; i < width_; ++i) {
    std::cout << "-";
  }
  std::cout << "+\n";
}

int Map::GetWidth() const {
  return width_;
}

int Map::GetHeight() const {
  return height_;
}

bool Map::IsValidPosition(const std::pair<int, int>& position) const {
  int x = position.first;
  int y = position.second;
  
  // Check if position is within map boundaries
  return (x >= 0 && x < width_ && y >= 0 && y < height_);
}