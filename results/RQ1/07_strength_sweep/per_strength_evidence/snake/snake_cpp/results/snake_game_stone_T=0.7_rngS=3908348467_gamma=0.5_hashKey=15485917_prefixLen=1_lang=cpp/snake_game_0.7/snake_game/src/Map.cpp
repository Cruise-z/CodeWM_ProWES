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
  // Ensure minimum dimensions
  if (width_ <= 0) width_ = 20;
  if (height_ <= 0) height_ = 20;
}

void Map::Draw() const {
  // Placeholder implementation for drawing the map
  // In a real implementation, this would render the map to console or a graphics buffer
  std::cout << "Drawing map of size " << width_ << "x" << height_ << "\n";
}

int Map::GetWidth() const {
  return width_;
}

int Map::GetHeight() const {
  return height_;
}

bool Map::IsWithinBounds(const std::pair<int, int>& position) const {
  int x = position.first;
  int y = position.second;
  return (x >= 0 && x < width_ && y >= 0 && y < height_);
}