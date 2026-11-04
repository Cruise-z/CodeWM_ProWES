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

Map::Map() : width_(kDefaultWidth), height_(kDefaultHeight) {
  // Initialize map with default dimensions
}

void Map::draw() const {
  // Simple ASCII representation of the map
  // In a real implementation, this could be more sophisticated
  for (int i = 0; i < height_; ++i) {
    for (int j = 0; j < width_; ++j) {
      // Print border or empty space
      if (i == 0 || i == height_ - 1 || j == 0 || j == width_ - 1) {
        std::cout << "#";
      } else {
        std::cout << " ";
      }
    }
    std::cout << "\n";
  }
}

std::pair<int, int> Map::get_bounds() const {
  return std::make_pair(width_, height_);
}