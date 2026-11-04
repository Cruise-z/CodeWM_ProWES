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
  if (width_ <= 0 || height_ <= 0) {
    throw std::invalid_argument("Map dimensions must be positive");
  }
}

int Map::getWidth() const {
  return width_;
}

int Map::getHeight() const {
  return height_;
}

bool Map::isValidPosition(int x, int y) const {
  return (x >= 0 && x < width_ && y >= 0 && y < height_);
}

bool Map::isValidPosition(const std::vector<int>& position) const {
  if (position.size() != 2) {
    return false;
  }
  return isValidPosition(position[0], position[1]);
}

void Map::draw() const {
  // Draw the top border
  for (int i = 0; i < width_ + 2; ++i) {
    std::cout << "#";
  }
  std::cout << std::endl;
  
  // Draw the map content
  for (int y = 0; y < height_; ++y) {
    std::cout << "#";  // Left border
    for (int x = 0; x < width_; ++x) {
      std::cout << " ";  // Empty space for now
    }
    std::cout << "#" << std::endl;  // Right border
  }
  
  // Draw the bottom border
  for (int i = 0; i < width_ + 2; ++i) {
    std::cout << "#";
  }
  std::cout << std::endl;
}