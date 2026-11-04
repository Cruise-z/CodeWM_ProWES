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
    : width_(width),
      height_(height) {
  // Initialize the grid with empty spaces
  grid_.resize(height_, std::vector<char>(width_, ' '));
}

void Map::draw() const {
  // Draw the top border
  for (int i = 0; i < width_ + 2; ++i) {
    std::cout << "#";
  }
  std::cout << std::endl;
  
  // Draw the map content with left and right borders
  for (int y = 0; y < height_; ++y) {
    std::cout << "#";
    for (int x = 0; x < width_; ++x) {
      std::cout << grid_[y][x];
    }
    std::cout << "#" << std::endl;
  }
  
  // Draw the bottom border
  for (int i = 0; i < width_ + 2; ++i) {
    std::cout << "#";
  }
  std::cout << std::endl;
}

int Map::getWidth() const {
  return width_;
}

int Map::getHeight() const {
  return height_;
}

bool Map::isWithinBounds(int x, int y) const {
  return (x >= 0 && x < width_ && y >= 0 && y < height_);
}

bool Map::isSnakeOccupied(int x, int y) const {
  // This is a simplified version - in a real implementation,
  // we would need to know the snake's position to check occupation
  // For now, we'll assume no snake occupancy for simplicity
  return false;
}

bool Map::isFoodOccupied(int x, int y) const {
  // This is a simplified version - in a real implementation,
  // we would need to know the food's position to check occupation
  // For now, we'll assume no food occupancy for simplicity
  return false;
}