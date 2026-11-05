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
      height_(height) {
  // Validate dimensions
  if (width <= 0 || height <= 0) {
    throw std::invalid_argument("Map dimensions must be positive");
  }
}

void Map::Draw() const {
  // Create a simple grid representation for visualization
  // In a real implementation, this might interface with a graphics library
  for (int y = 0; y < height_; ++y) {
    for (int x = 0; x < width_; ++x) {
      // Print border characters
      if (x == 0 && y == 0) {
        std::cout << "+";  // Top-left corner
      } else if (x == width_ - 1 && y == 0) {
        std::cout << "+";  // Top-right corner
      } else if (x == 0 && y == height_ - 1) {
        std::cout << "+";  // Bottom-left corner
      } else if (x == width_ - 1 && y == height_ - 1) {
        std::cout << "+";  // Bottom-right corner
      } else if (x == 0 || x == width_ - 1) {
        std::cout << "|";  // Vertical borders
      } else if (y == 0 || y == height_ - 1) {
        std::cout << "-";  // Horizontal borders
      } else {
        std::cout << " ";  // Empty space inside
      }
    }
    std::cout << "\n";
  }
}

int Map::GetWidth() const {
  return width_;
}

int Map::GetHeight() const {
  return height_;
}

bool Map::IsValidPosition(const Position& pos) const {
  return pos.x >= 0 && pos.x < width_ && pos.y >= 0 && pos.y < height_;
}