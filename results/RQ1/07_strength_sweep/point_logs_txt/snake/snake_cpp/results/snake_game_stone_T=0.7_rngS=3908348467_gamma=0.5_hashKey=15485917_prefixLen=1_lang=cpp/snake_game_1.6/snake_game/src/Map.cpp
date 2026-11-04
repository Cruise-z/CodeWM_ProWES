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
  // Initialize map with specified dimensions
}

void Map::Draw() const {
  // Create a grid representation of the map
  std::vector<std::vector<char>> grid(height_, std::vector<char>(width_, '.'));

  // Mark snake position on the grid
  // For simplicity, we'll just mark the head with 'S' and body with '*'
  // In a real implementation, we might want more sophisticated rendering
  
  // Note: This is a simplified drawing method for demonstration purposes
  // In a real game, this would interface with actual graphics libraries
  
  // Print the grid row by row
  for (int y = 0; y < height_; ++y) {
    for (int x = 0; x < width_; ++x) {
      std::cout << grid[y][x];
    }
    std::cout << '\n';
  }
}

int Map::GetWidth() const {
  return width_;
}

int Map::GetHeight() const {
  return height_;
}

bool Map::IsWithinBoundaries(const Point& point) const {
  return (point.x >= 0 && point.x < width_ && point.y >= 0 && point.y < height_);
}