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

Map::Map(int width, int height)
    : width_(width),
      height_(height) {
  // Initialize map with specified dimensions
  // Default values are handled by constructor parameters
}

bool Map::isValidPosition(int x, int y) const {
  // Check if position is within map boundaries
  // Valid positions are within [0, width) and [0, height)
  return (x >= 0 && x < width_ && y >= 0 && y < height_);
}

int Map::getWidth() const {
  // Return the width of the map
  return width_;
}

int Map::getHeight() const {
  // Return the height of the map
  return height_;
}