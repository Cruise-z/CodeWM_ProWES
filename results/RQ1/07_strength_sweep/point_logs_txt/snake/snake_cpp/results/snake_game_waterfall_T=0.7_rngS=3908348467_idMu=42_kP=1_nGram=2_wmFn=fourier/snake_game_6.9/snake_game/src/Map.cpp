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
    : width_(width > 0 ? width : 10),
      height_(height > 0 ? height : 10) {
  // Initialize the grid with empty spaces
  grid_.resize(height_, std::vector<char>(width_, '.'));
}

void Map::Draw() const {
  // Draw the top border
  for (int i = 0; i < width_ + 2; ++i) {
    std::cout << "-";
  }
  std::cout << std::endl;
  
  // Draw each row of the map
  for (int y = 0; y < height_; ++y) {
    std::cout << "|";  // Left border
    for (int x = 0; x < width_; ++x) {
      std::cout << grid_[y][x];
    }
    std::cout << "|" << std::endl;  // Right border
  }
  
  // Draw the bottom border
  for (int i = 0; i < width_ + 2; ++i) {
    std::cout << "-";
  }
  std::cout << std::endl;
}

int Map::GetWidth() const {
  return width_;
}

int Map::GetHeight() const {
  return height_;
}

bool Map::IsWithinBounds(const Position& position) const {
  return (position.x >= 0 && position.x < width_ && 
          position.y >= 0 && position.y < height_);
}