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

Map::Map() : width_(kDefaultWidth), height_(kDefaultHeight) {}

void Map::draw() {
  // Clear screen (platform-specific)
  #ifdef _WIN32
    system("cls");
  #else
    system("clear");
  #endif

  // Draw top border
  for (int i = 0; i < width_ + 2; ++i) {
    std::cout << "-";
  }
  std::cout << std::endl;

  // Draw map content
  for (int y = 0; y < height_; ++y) {
    std::cout << "|";  // Left border
    for (int x = 0; x < width_; ++x) {
      std::cout << " ";  // Empty space for now
    }
    std::cout << "|" << std::endl;  // Right border
  }

  // Draw bottom border
  for (int i = 0; i < width_ + 2; ++i) {
    std::cout << "-";
  }
  std::cout << std::endl;
}

bool Map::IsWithinBounds(const std::pair<int, int>& position) const {
  return (position.first >= 0 && position.first < width_ &&
          position.second >= 0 && position.second < height_);
}

int Map::GetWidth() const {
  return width_;
}

int Map::GetHeight() const {
  return height_;
}