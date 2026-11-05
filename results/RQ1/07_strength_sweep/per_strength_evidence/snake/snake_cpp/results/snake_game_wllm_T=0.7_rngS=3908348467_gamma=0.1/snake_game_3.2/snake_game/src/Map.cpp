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

Map::Map(int16_t width, int16_t height)
    : width_(width),
      height_(height) {
  // Ensure minimum map size
  if (width_ < 1) width_ = 1;
  if (height_ < 1) height_ = 1;
}

void Map::Draw() const {
  // Create a simple ASCII representation of the map
  // In a real implementation, this would interface with a graphics library
  std::cout << "+";
  for (int16_t i = 0; i < width_; ++i) {
    std::cout << "-";
  }
  std::cout << "+" << std::endl;
  
  for (int16_t i = 0; i < height_; ++i) {
    std::cout << "|";
    for (int16_t j = 0; j < width_; ++j) {
      std::cout << " ";
    }
    std::cout << "|" << std::endl;
  }
  
  std::cout << "+";
  for (int16_t i = 0; i < width_; ++i) {
    std::cout << "-";
  }
  std::cout << "+" << std::endl;
}

int16_t Map::GetWidth() const {
  return width_;
}

int16_t Map::GetHeight() const {
  return height_;
}

bool Map::IsWithinBounds(const Point& point) const {
  return (point.x >= 0 && point.x < width_ && 
          point.y >= 0 && point.y < height_);
}