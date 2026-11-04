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
    : width_(width),
      height_(height),
      grid_(height, std::vector<bool>(width, false)) {
  // Initialize the grid with all false values (unoccupied)
}

void Map::Draw() const {
  // Simple ASCII representation of the map
  // Top border
  for (int i = 0; i < width_ + 2; ++i) {
    std::cout << "-";
  }
  std::cout << "\n";
  
  // Map content with left and right borders
  for (int y = 0; y < height_; ++y) {
    std::cout << "|";  // Left border
    for (int x = 0; x < width_; ++x) {
      // For visualization purposes, we could mark snake or food here
      // But for now, just show empty space
      std::cout << " ";
    }
    std::cout << "|\n";  // Right border
  }
  
  // Bottom border
  for (int i = 0; i < width_ + 2; ++i) {
    std::cout << "-";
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
  int x = position.first;
  int y = position.second;
  return (x >= 0 && x < width_ && y >= 0 && y < height_);
}

bool Map::IsOccupiedBySnake(
    const std::pair<int, int>& position,
    const std::vector<std::pair<int, int>>& snake_positions) const {
  // Check if the given position matches any snake segment
  for (const auto& segment : snake_positions) {
    if (segment.first == position.first && segment.second == position.second) {
      return true;
    }
  }
  return false;
}