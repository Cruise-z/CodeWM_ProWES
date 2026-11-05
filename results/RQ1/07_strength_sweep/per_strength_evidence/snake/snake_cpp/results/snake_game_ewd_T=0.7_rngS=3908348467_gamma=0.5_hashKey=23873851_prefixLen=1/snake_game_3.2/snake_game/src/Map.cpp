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

namespace snake_game {

Map::Map() : width_(10), height_(10) {}

Map::Map(int width, int height) : width_(width), height_(height) {
  if (width <= 0 || height <= 0) {
    throw std::invalid_argument("Map dimensions must be positive");
  }
}

int Map::get_width() const {
  return width_;
}

int Map::get_height() const {
  return height_;
}

bool Map::is_valid_position(const Position& pos) const {
  return (pos.first >= 0 && pos.first < width_ && 
          pos.second >= 0 && pos.second < height_);
}

void Map::draw() const {
  // Placeholder implementation for drawing the map
  // In a real implementation, this would render the map to console or graphics
  std::cout << "Drawing map " << width_ << "x" << height_ << std::endl;
}

}  // namespace snake_game