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
#include <iomanip>

Map::Map(int width, int height)
    : width_(width),
      height_(height) {
  // Initialize the grid with zeros (empty cells)
  grid_.resize(height_);
  for (auto& row : grid_) {
    row.resize(width_, 0);
  }
}

void Map::Draw() const {
  // Create a temporary grid for drawing
  std::vector<std::vector<int>> display_grid = grid_;
  
  // Draw the snake (represented by 1)
  // Note: This is a simplified drawing approach for demonstration
  // In a real implementation, we'd need to properly track snake positions
  
  // Draw the borders
  std::cout << "+" << std::string(width_, '-') << "+" << std::endl;
  
  // Draw each row of the grid
  for (int y = 0; y < height_; ++y) {
    std::cout << "|";
    for (int x = 0; x < width_; ++x) {
      if (display_grid[y][x] == 0) {
        std::cout << " ";  // Empty space
      } else if (display_grid[y][x] == 1) {
        std::cout << "O";  // Snake segment
      } else if (display_grid[y][x] == 2) {
        std::cout << "*";  // Food
      }
    }
    std::cout << "|" << std::endl;
  }
  
  // Draw the bottom border
  std::cout << "+" << std::string(width_, '-') << "+" << std::endl;
}

int Map::GetWidth() const {
  return width_;
}

int Map::GetHeight() const {
  return height_;
}

bool Map::IsWithinBounds(const Position& pos) const {
  return pos.x >= 0 && pos.x < width_ && pos.y >= 0 && pos.y < height_;
}