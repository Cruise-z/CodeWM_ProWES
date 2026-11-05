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
}

void Map::draw() const {
  // Placeholder for rendering logic
  // In a real implementation, this would draw the map
  // For now, we'll just print a simple representation
  std::cout << "Drawing map of size " << width_ << "x" << height_ << std::endl;
}

bool Map::check_boundary_collision(const std::pair<int, int>& pos) const {
  return (pos.first < 0 || pos.first >= width_ ||
          pos.second < 0 || pos.second >= height_);
}

int Map::get_width() const {
  return width_;
}

int Map::get_height() const {
  return height_;
}