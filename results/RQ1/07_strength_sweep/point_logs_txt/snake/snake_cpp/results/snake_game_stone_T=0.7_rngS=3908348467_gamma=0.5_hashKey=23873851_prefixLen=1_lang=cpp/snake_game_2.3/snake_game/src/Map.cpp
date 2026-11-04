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
  if (width <= 0 || height <= 0) {
    throw std::invalid_argument("Map dimensions must be positive");
  }
}

void Map::draw() const {
  // Placeholder for rendering logic
  // In a real implementation, this would draw the map state
  std::cout << "Drawing map of size " << width_ << "x" << height_ << std::endl;
}

int Map::get_width() const {
  return width_;
}

int Map::get_height() const {
  return height_;
}

bool Map::is_within_bounds(std::pair<int, int> position) const {
  return position.first >= 0 && position.first < width_ &&
         position.second >= 0 && position.second < height_;
}

bool Map::is_collision(std::pair<int, int> position) const {
  return !is_within_bounds(position);
}