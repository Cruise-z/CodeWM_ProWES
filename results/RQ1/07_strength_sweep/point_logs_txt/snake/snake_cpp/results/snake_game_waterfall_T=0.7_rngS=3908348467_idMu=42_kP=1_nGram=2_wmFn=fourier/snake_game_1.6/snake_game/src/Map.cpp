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

Map::Map(size_t width, size_t height)
    : width_(width),
      height_(height) {}

void Map::Draw() const {
  // Create a 2D grid to represent the map
  std::vector<std::vector<char>> grid(height_, std::vector<char>(width_, ' '));
  
  // Draw the boundaries
  for (size_t i = 0; i < width_; ++i) {
    grid[0][i] = '#';
    grid[height_ - 1][i] = '#';
  }
  for (size_t i = 0; i < height_; ++i) {
    grid[i][0] = '#';
    grid[i][width_ - 1] = '#';
  }
  
  // Print the grid
  for (size_t i = 0; i < height_; ++i) {
    for (size_t j = 0; j < width_; ++j) {
      std::cout << grid[i][j];
    }
    std::cout << '\n';
  }
}

size_t Map::GetWidth() const {
  return width_;
}

size_t Map::GetHeight() const {
  return height_;
}

bool Map::IsValidPosition(int x, int y) const {
  return (x >= 0 && x < static_cast<int>(width_) && 
          y >= 0 && y < static_cast<int>(height_));
}