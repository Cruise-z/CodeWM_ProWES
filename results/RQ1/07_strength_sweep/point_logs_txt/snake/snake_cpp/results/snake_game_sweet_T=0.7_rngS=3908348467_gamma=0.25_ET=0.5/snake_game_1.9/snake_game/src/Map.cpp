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

Map::Map()
    : width_(kDefaultWidth),
      height_(kDefaultHeight),
      grid_(kDefaultHeight, std::vector<char>(kDefaultWidth, ' ')) {}

void Map::Draw() const {
  // Draw top border
  for (int i = 0; i < width_ + 2; ++i) {
    std::cout << '#';
  }
  std::cout << std::endl;
  
  // Draw map content with left and right borders
  for (int y = 0; y < height_; ++y) {
    std::cout << '#';  // Left border
    for (int x = 0; x < width_; ++x) {
      std::cout << grid_[y][x];
    }
    std::cout << '#';  // Right border
    std::cout << std::endl;
  }
  
  // Draw bottom border
  for (int i = 0; i < width_ + 2; ++i) {
    std::cout << '#';
  }
  std::cout << std::endl;
}

bool Map::IsWithinBounds(const Position& pos) const {
  return (pos.x >= 0 && pos.x < width_ && pos.y >= 0 && pos.y < height_);
}

int Map::GetWidth() const {
  return width_;
}

int Map::GetHeight() const {
  return height_;
}