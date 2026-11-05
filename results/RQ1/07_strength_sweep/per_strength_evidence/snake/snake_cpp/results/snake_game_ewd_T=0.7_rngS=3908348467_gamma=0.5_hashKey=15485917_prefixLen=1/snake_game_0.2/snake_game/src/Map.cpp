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
    : width_(width), height_(height) {}

void Map::Draw() const {
  // Create a grid representation of the map
  std::vector<std::vector<char>> grid(height_, std::vector<char>(width_, ' '));
  
  // Mark snake positions
  // Note: In a more complete implementation, we would need access to snake body positions
  // For now, we'll just mark the boundaries
  
  // Draw top border
  for (int i = 0; i < width_; ++i) {
    grid[0][i] = '-';
  }
  
  // Draw bottom border
  for (int i = 0; i < width_; ++i) {
    grid[height_ - 1][i] = '-';
  }
  
  // Draw side borders
  for (int i = 0; i < height_; ++i) {
    grid[i][0] = '|';
    grid[i][width_ - 1] = '|';
  }
  
  // Draw the grid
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

bool Map::IsWithinBounds(const Position& position) const {
  return (position.first >= 0 && position.first < width_ &&
          position.second >= 0 && position.second < height_);
}

bool Map::IsSnakeOccupied(const Position& position) const {
  // In a full implementation, this would check if the snake occupies this position
  // For now, we assume no snake occupancy for simplicity
  return false;
}

bool Map::IsFoodOccupied(const Position& position) const {
  // In a full implementation, this would check if food occupies this position
  // For now, we assume no food occupancy for simplicity
  return false;
}