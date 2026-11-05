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

Map::Map()
    : width_(kDefaultWidth),
      height_(kDefaultHeight) {
}

void Map::Draw() const {
  // Create a grid representation of the map
  std::vector<std::vector<char>> grid(height_, std::vector<char>(width_, ' '));
  
  // Draw boundaries
  for (int i = 0; i < width_; ++i) {
    grid[0][i] = '#';
    grid[height_ - 1][i] = '#';
  }
  for (int i = 0; i < height_; ++i) {
    grid[i][0] = '#';
    grid[i][width_ - 1] = '#';
  }
  
  // Draw the grid
  for (const auto& row : grid) {
    for (char cell : row) {
      std::cout << cell;
    }
    std::cout << '\n';
  }
}

bool Map::IsWithinBounds(Position position) const {
  return (position.x >= 0 && position.x < width_ && 
          position.y >= 0 && position.y < height_);
}

int Map::GetWidth() const {
  return width_;
}

int Map::GetHeight() const {
  return height_;
}