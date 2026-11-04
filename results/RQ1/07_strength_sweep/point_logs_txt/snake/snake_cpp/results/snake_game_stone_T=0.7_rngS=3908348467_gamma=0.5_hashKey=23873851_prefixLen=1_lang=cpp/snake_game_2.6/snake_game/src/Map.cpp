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

Map::Map(int width, int height)
    : width_(width), height_(height) {
  // Initialize the grid with zeros (empty spaces)
  grid_.resize(height_, std::vector<int>(width_, 0));
}

void Map::Draw() const {
  // Create a copy of the grid for drawing
  auto draw_grid = grid_;
  
  // Mark snake positions (1) and food position (2) on the grid
  // Note: This is a simplified drawing method for demonstration
  // In a real implementation, you might want to get snake segments and food position
  // from the actual game objects
  
  // For now, just print a simple representation
  for (int y = 0; y < height_; ++y) {
    for (int x = 0; x < width_; ++x) {
      if (draw_grid[y][x] == 0) {
        std::cout << ".";  // Empty space
      } else if (draw_grid[y][x] == 1) {
        std::cout << "S";  // Snake
      } else if (draw_grid[y][x] == 2) {
        std::cout << "F";  // Food
      }
    }
    std::cout << "\n";
  }
  std::cout << "\n";
}

int Map::GetWidth() const {
  return width_;
}

int Map::GetHeight() const {
  return height_;
}

bool Map::IsWithinBounds(const std::pair<int, int>& position) const {
  return (position.first >= 0 && position.first < width_ &&
          position.second >= 0 && position.second < height_);
}

bool Map::IsSnakeOccupied(const std::pair<int, int>& position) const {
  // Check if the position is within bounds
  if (!IsWithinBounds(position)) {
    return false;
  }
  
  // Check if the position is occupied by the snake
  return grid_[position.second][position.first] == 1;
}