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

namespace snake_game {

Map::Map() : width_(kDefaultWidth), height_(kDefaultHeight) {}

void Map::Draw() const {
  // Create a simple grid representation
  for (int y = 0; y < height_; ++y) {
    for (int x = 0; x < width_; ++x) {
      Position pos(x, y);
      
      // Check if this position is an obstacle
      if (IsCollision(pos)) {
        std::cout << "X ";  // Obstacle
      } else {
        std::cout << ". ";  // Empty space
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

bool Map::IsCollision(const Position& position) const {
  // Check if position collides with any obstacles
  for (const auto& obstacle : obstacles_) {
    if (obstacle == position) {
      return true;
    }
  }
  return false;
}

void Map::SetDimensions(int width, int height) {
  width_ = width;
  height_ = height;
}

void Map::AddObstacle(const Position& position) {
  obstacles_.push_back(position);
}

}  // namespace snake_game