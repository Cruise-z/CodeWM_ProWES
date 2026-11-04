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
    : width_(width), height_(height), grid_(height, std::vector<bool>(width, false)) {
  // Initialize the grid with default values
}

void Map::Draw() const {
  // Simple ASCII drawing of the map boundaries
  // Top border
  for (int i = 0; i < width_ + 2; ++i) {
    std::cout << "#";
  }
  std::cout << "\n";
  
  // Map content with left and right borders
  for (int y = 0; y < height_; ++y) {
    std::cout << "#";  // Left border
    for (int x = 0; x < width_; ++x) {
      // In a full implementation, we would draw the snake and food here
      // For now, we just show empty space
      std::cout << " ";
    }
    std::cout << "#\n";  // Right border
  }
  
  // Bottom border
  for (int i = 0; i < width_ + 2; ++i) {
    std::cout << "#";
  }
  std::cout << "\n";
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

bool Map::IsOccupiedBySnake(const Point& point, const Snake& snake) const {
  // Check if any segment of the snake occupies the given point
  for (const auto& segment : snake.GetBody()) {
    if (segment.x == point.x && segment.y == point.y) {
      return true;
    }
  }
  return false;
}