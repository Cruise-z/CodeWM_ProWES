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

Map::Map()
    : width_(kDefaultWidth),
      height_(kDefaultHeight) {}

void Map::draw() const {
  // Create a simple grid representation of the map
  for (int y = 0; y < height_; ++y) {
    for (int x = 0; x < width_; ++x) {
      // Print boundary walls
      if (x == 0 || x == width_ - 1 || y == 0 || y == height_ - 1) {
        std::cout << "#";
      } else {
        std::cout << " ";
      }
    }
    std::cout << "\n";
  }
}

int Map::get_width() const {
  return width_;
}

int Map::get_height() const {
  return height_;
}

bool Map::is_within_bounds(const Point& point) const {
  return (point.x >= 0 && point.x < width_ && point.y >= 0 && point.y < height_);
}

bool Map::is_boundary_collision(const Point& point) const {
  return (point.x < 0 || point.x >= width_ || point.y < 0 || point.y >= height_);
}

}  // namespace snake_game