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

Map::Map()
    : width_(kDefaultWidth),
      height_(kDefaultHeight) {
}

void Map::draw() {
  // Create a simple representation of the map
  // In a real implementation, this might involve drawing to a console or graphics buffer
  std::cout << "Drawing map with dimensions: " << width_ << "x" << height_ << std::endl;
  // Placeholder for actual drawing logic
}

int Map::get_width() const {
  return width_;
}

int Map::get_height() const {
  return height_;
}

bool Map::is_within_bounds(int x, int y) const {
  return (x >= 0 && x < width_ && y >= 0 && y < height_);
}