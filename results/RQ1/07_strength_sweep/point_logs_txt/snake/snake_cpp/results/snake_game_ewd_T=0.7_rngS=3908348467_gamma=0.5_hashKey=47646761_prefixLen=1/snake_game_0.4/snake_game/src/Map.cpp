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
  // Initialize map with specified dimensions
}

void Map::Draw() const {
  // Create a 2D grid representation of the map
  std::vector<std::vector<char>> grid(height_, std::vector<char>(width_, ' '));
  
  // Draw boundaries
  for (int i = 0; i < width_; ++i) {
    grid[0][i] = '#';           // Top boundary
    grid[height_ - 1][i] = '#'; // Bottom boundary
  }
  for (int i = 0; i < height_; ++i) {
    grid[i][0] = '#';           // Left boundary
    grid[i][width_ - 1] = '#';  // Right boundary
  }
  
  // Print the grid
  for (int i = 0; i < height_; ++i) {
    for (int j = 0; j < width_; ++j) {
      std::cout << grid[i][j];
    }
    std::cout << std::endl;
  }
}

int Map::GetWidth() const {
  return width_;
}

int Map::GetHeight() const {
  return height_;
}

bool Map::IsWithinBounds(const std::pair<int, int>& position) const {
  int x = position.first;
  int y = position.second;
  return (x >= 0 && x < width_ && y >= 0 && y < height_);
}

bool Map::IsOccupiedBySnake(const std::pair<int, int>& position, const Snake& snake) const {
  // Check if any snake segment occupies the given position
  auto snake_positions = snake.GetPositions();
  Position pos{position.first, position.second};
  
  return std::find(snake_positions.begin(), snake_positions.end(), pos) != snake_positions.end();
}