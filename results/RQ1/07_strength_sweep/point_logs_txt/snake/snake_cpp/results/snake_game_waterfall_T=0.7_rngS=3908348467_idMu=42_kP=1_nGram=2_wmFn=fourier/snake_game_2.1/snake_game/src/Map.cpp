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
#include <iomanip>

Map::Map(int width, int height) : width_(width), height_(height) {
  // Initialize the grid with empty spaces
  grid_.resize(height_);
  for (int i = 0; i < height_; ++i) {
    grid_[i].resize(width_, ' ');
  }
}

void Map::Draw() const {
  // Draw top border
  std::cout << "+";
  for (int i = 0; i < width_; ++i) {
    std::cout << "-";
  }
  std::cout << "+" << std::endl;
  
  // Draw each row of the map
  for (int i = 0; i < height_; ++i) {
    std::cout << "|";
    for (int j = 0; j < width_; ++j) {
      std::cout << grid_[i][j];
    }
    std::cout << "|" << std::endl;
  }
  
  // Draw bottom border
  std::cout << "+";
  for (int i = 0; i < width_; ++i) {
    std::cout << "-";
  }
  std::cout << "+" << std::endl;
}

int Map::GetWidth() const {
  return width_;
}

int Map::GetHeight() const {
  return height_;
}

bool Map::IsWithinBounds(const Position& pos) const {
  return (pos.x >= 0 && pos.x < width_ && pos.y >= 0 && pos.y < height_);
}