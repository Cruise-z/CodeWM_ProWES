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

Map::Map(uint32_t width, uint32_t height)
    : width_(width),
      height_(height) {
}

void Map::Draw() const {
  // Placeholder implementation for drawing the map
  // In a real implementation, this would render the map to console or graphics
  std::cout << "Drawing map with dimensions: " << width_ << "x" << height_ << std::endl;
}

MapDimensions Map::GetDimensions() const {
  return {width_, height_};
}

bool Map::IsWithinBounds(int32_t x, int32_t y) const {
  return (x >= 0 && x < static_cast<int32_t>(width_) &&
          y >= 0 && y < static_cast<int32_t>(height_));
}