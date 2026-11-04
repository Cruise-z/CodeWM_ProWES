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
  // Validate map dimensions
  if (width <= 0 || height <= 0) {
    throw std::invalid_argument("Map dimensions must be positive");
  }
}

void Map::Draw() const {
  // Create a grid representation of the map
  std::vector<std::vector<char>> grid(height_, std::vector<char>(width_, ' '));
  
  // Draw boundaries
  for (int i = 0; i < width_; ++i) {
    grid[0][i] = '-';
    grid[height_ - 1][i] = '-';
  }
  for (int i = 0; i < height_; ++i) {
    grid[i][0] = '|';
    grid[i][width_ - 1] = '|';
  }
  
  // Fill in the grid with content
  // Note: In a real implementation, we would draw the snake and food here
  // For now, we just show the boundaries
  
  // Print the grid
  for (const auto& row : grid) {
    for (char cell : row) {
      std::cout << cell;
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

bool Map::IsWithinBounds(const Point& point) const {
  return (point.x >= 0 && point.x < width_ && point.y >= 0 && point.y < height_);
}

bool Map::IsOccupiedBySnake(const Point& point, 
                           const std::vector<Point>& snake_segments) const {
  return std::find(snake_segments.begin(), snake_segments.end(), point) != snake_segments.end();
}