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

Map::Map(int width, int height) : width_(width), height_(height) {}

void Map::Draw() const {
  // Create a simple grid representation
  // In a real implementation, this might draw to console or a graphics buffer
  for (int y = 0; y < height_; ++y) {
    for (int x = 0; x < width_; ++x) {
      // For now, just print a simple border
      if (x == 0 || x == width_ - 1 || y == 0 || y == height_ - 1) {
        std::cout << "#";
      } else {
        std::cout << " ";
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

bool Map::IsWithinBounds(const Position& position) const {
  return (position.first >= 0 && position.first < width_ &&
          position.second >= 0 && position.second < height_);
}

bool Map::IsSnakeOccupied(const Position& position) const {
  // This is a placeholder implementation
  // In a full implementation, this would check against actual snake positions
  return false;
}

bool Map::IsFoodOccupied(const Position& position) const {
  // This is a placeholder implementation
  // In a full implementation, this would check against actual food positions
  return false;
}