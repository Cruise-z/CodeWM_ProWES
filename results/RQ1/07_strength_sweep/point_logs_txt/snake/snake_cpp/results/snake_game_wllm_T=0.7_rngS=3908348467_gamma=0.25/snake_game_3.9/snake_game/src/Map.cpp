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

bool Map::IsValidPosition(const Position& position) const {
  return (position.x >= 0 && position.x < width_ &&
          position.y >= 0 && position.y < height_);
}

int Map::GetWidth() const {
  return width_;
}

int Map::GetHeight() const {
  return height_;
}

void Map::Draw() const {
  // Simple ASCII representation of the map
  // In a real implementation, this might interface with a graphics library
  std::cout << "Map boundaries: " << width_ << "x" << height_ << std::endl;
  
  // Draw top border
  for (int i = 0; i < width_ + 2; ++i) {
    std::cout << "-";
  }
  std::cout << std::endl;
  
  // Draw middle rows
  for (int y = 0; y < height_; ++y) {
    std::cout << "|";
    for (int x = 0; x < width_; ++x) {
      std::cout << " ";
    }
    std::cout << "|" << std::endl;
  }
  
  // Draw bottom border
  for (int i = 0; i < width_ + 2; ++i) {
    std::cout << "-";
  }
  std::cout << std::endl;
}